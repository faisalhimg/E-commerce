package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vc.perfumestoreproject.enums.OrderStatus;
import org.vc.perfumestoreproject.enums.PaymentStatus;
import org.vc.perfumestoreproject.entity.Order;
import org.vc.perfumestoreproject.entity.OrderItem;
import org.vc.perfumestoreproject.entity.Payment;
import org.vc.perfumestoreproject.entity.Product;
import org.vc.perfumestoreproject.repository.OrderRepository;
import org.vc.perfumestoreproject.repository.PaymentRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PaymentService {

    private final OrderRepository orderRepository;
    private final OrderService orderService;
    private final PaymentRepository paymentRepository;
    private final InvoiceService invoiceService;


    public PaymentService(OrderRepository orderRepository,
                          OrderService orderService,
                          PaymentRepository paymentRepository,
                          InvoiceService invoiceService) {
        this.orderRepository = orderRepository;
        this.orderService = orderService;
        this.paymentRepository = paymentRepository;
        this.invoiceService = invoiceService;
    }

    //Add payment method
    @Transactional
    public Payment addPayment(Long orderId, Payment incomingPayment){

        //Find Order
        Order order = orderService.getOrder(orderId);

        //Check if Order is canceled or paid
        if(order.getStatus() == OrderStatus.CANCELLED || order.getStatus() == OrderStatus.PAID){
            throw new RuntimeException("Cannot add payment to a " + order.getStatus() + " order.");
        }

        //Add the new payments to the order using either constructor or helper methods
        Payment payment = new Payment();
        payment.setAmount(incomingPayment.getAmount());
        payment.setPaymentMethod(incomingPayment.getPaymentMethod());
        order.addPayment(payment);

        //Sum all approved payments on this order
        BigDecimal totalApproved = BigDecimal.ZERO;
        List<Payment> totalPayments = order.getPayments();
        for(Payment p : totalPayments){
            totalApproved = totalApproved.add(p.getAmount());
        }

//        BigDecimal totalApproved = order.getPayments().stream()
//                .filter(p -> p.getPaymentStatus() == PaymentStatus.APPROVED)
//                .map(Payment::getPaymentAmount)
//                .reduce(BigDecimal.ZERO, BigDecimal::add);

        //Compare totalApproved to total amount
        if(totalApproved.compareTo(order.getTotalAmount()) >= 0){
            order.setStatus(OrderStatus.PAID);
            payment.setPaymentStatus(PaymentStatus.APPROVED);
        } else if(totalApproved.compareTo(BigDecimal.ZERO) > 0){
            order.setStatus(OrderStatus.PENDING);
            payment.setPaymentStatus(PaymentStatus.PENDING);
        }

        //Save Order
        orderRepository.save(order);

        //Return the payment made
        return payment;
    }

    //Get All Payments
    @Transactional
    public List<Payment> getAllPayments(){
        return paymentRepository.findAll();
    }

    //Get Payment by Order
    @Transactional
    public List<Payment> getPaymentByOrderId(Long id){
        Order order = orderService.getOrder(id);

        return List.copyOf(order.getPayments());
    }

    //Delete Payment Not advisable for production. Only for testing purpose
    @Transactional
    public void deletePayment(Long paymentId){
        //check if payment exist
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(()->
                new RuntimeException("No Payment Found"));
        if(payment.getPaymentStatus() == PaymentStatus.APPROVED){
            throw new RuntimeException("Cannot delete approved payment");
        }
        Order order = payment.getOrder();

        //Remove from parent list so that hibernate doesn't re-persist it
        order.removePayment(payment);
        paymentRepository.delete(payment);

        //Cancel order and restock(only if not already canceled)
        if(order.getStatus() != OrderStatus.CANCELLED){
            order.setStatus(OrderStatus.CANCELLED);

            for (OrderItem item : order.getItems()){
                Product product = item.getProduct();
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            }
        }
    }
    //Update Payment
    @Transactional
    public void updatePayment(Long id, PaymentStatus status){
        //Get payment
        Payment payment = paymentRepository.findById(id).orElseThrow(()-> new RuntimeException("No Payment Found"));
        Order order = payment.getOrder();
        if(payment.getPaymentStatus() == PaymentStatus.APPROVED ||
        payment.getPaymentStatus() == PaymentStatus.CANCELLED){
            throw new RuntimeException("You cannot modify a payment with status " + payment.getPaymentStatus());
        }

        if(payment.getPaymentStatus() == status){
            return;
        }
        payment.setPaymentStatus(status);

            if(status == PaymentStatus.APPROVED){
                //check if payment is approved and does the amount cover full order
                BigDecimal totalApproved = BigDecimal.ZERO;
                List<Payment> totalPayments = order.getPayments();
                for(Payment p : totalPayments) {
                    if (p.getPaymentStatus() == PaymentStatus.APPROVED) {
                        totalApproved = totalApproved.add(p.getAmount());
                    }
                    if (totalApproved.compareTo(order.getTotalAmount()) >= 0) {
                        order.setStatus(OrderStatus.PAID);
                        invoiceService.generateInvoiceForOrder(order);

                    } else {
                        order.setStatus(OrderStatus.PENDING);
                    }
                }

                //if status is equal to cancelled
            } else if(status == PaymentStatus.CANCELLED){
                if(order.getStatus() != OrderStatus.CANCELLED){
                    order.setStatus(OrderStatus.CANCELLED);
                    //if canceled restock
                    for (OrderItem item : order.getItems()){
                        Product product = item.getProduct();
                        product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
                    }
                }
                //if status is declined keep order open as pending
            } else if(status == PaymentStatus.DECLINED || status == PaymentStatus.PENDING){
                if(order.getStatus() != OrderStatus.PAID && order.getStatus() != OrderStatus.CANCELLED){
                order.setStatus(OrderStatus.PENDING);
                }
            }
        orderRepository.save(order);
    }

}
