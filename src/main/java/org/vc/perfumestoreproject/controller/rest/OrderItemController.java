//package org.vc.perfumestoreproject.controller.rest;
//
//import jakarta.validation.Valid;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.vc.perfumestoreproject.entity.OrderItem;
//import org.vc.perfumestoreproject.service.OrderItemService;
//
//import java.util.List;
//
//@RestController()
//@RequestMapping("/api")
//public class OrderItemController {
//    private final OrderItemService orderItemService;
//    public OrderItemController(OrderItemService orderItemService){
//        this.orderItemService = orderItemService;
//    }
//
//    //Add Order Item
//    @PostMapping("/order/{Oid}/items")
//    public ResponseEntity<OrderItem> addOrderItem(@Valid @PathVariable Long Oid,
//                                                  @Valid @RequestParam Long Pid,
//                                                  @Valid @RequestBody OrderItem orderItem){
//        OrderItem item = orderItemService.addOrderItem(Oid, Pid, orderItem);
//        return ResponseEntity.status(HttpStatus.CREATED).body(item);
//    }
//
//    //Get All Order Item
//    @GetMapping("/items")
//    public List<OrderItem> getAllOrderItems(){
//        return orderItemService.getAllItems();
//    }
//
//
//
//}
