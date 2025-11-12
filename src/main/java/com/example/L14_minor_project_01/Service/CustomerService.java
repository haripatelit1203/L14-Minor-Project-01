package com.example.L14_minor_project_01.Service;

import com.example.L14_minor_project_01.DTO.*;
import com.example.L14_minor_project_01.Entity.*;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Repo.OrderRepo;
import com.example.L14_minor_project_01.Repo.ProductRepo;
import com.example.L14_minor_project_01.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private RedisTemplate<String,List<ProductDTO>> redisTemplate;

    public List<ProductDTO>  getProductByKeyword(String keyword, Pageable pageable){
        String key = "Search:"+keyword+":"+pageable.getPageNumber()+":"+pageable.getPageSize();
        List<ProductDTO> result = redisTemplate.opsForValue().get(key);
        if(result == null){
            List<Product> productList = productRepo.findByNameContaining(keyword,pageable);
            result = new ArrayList<>();
            for(Product product : productList){
                ProductDTO productDTO = ProductDTO.buildDTOFromProduct(product);
                result.add(productDTO);
            }
            redisTemplate.opsForValue().set(key,result);
        }
        return result;
    }

    public ProductDTO getProduct(Long id){
        Product product = productRepo.findById(id).get();
        ProductDTO productDTO = ProductDTO.buildDTOFromProduct(product);
        return productDTO;
    }

    @Transactional
    public OrderDetailDTO addToOrder(AddToOrderDTO addToOrderDTO) throws NotFoundException{
        Product product = productRepo.findById(addToOrderDTO.getProductId()).orElseThrow(()->new NotFoundException("Product Does not Exist"));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Order> orderList = orderRepo.findByStatusAndUser(OrderStatus.DRAFT,user);
        Order existingOrder;
        if(!orderList.isEmpty()){
            existingOrder = orderList.get(0);
        }
        else {
            existingOrder = Order.builder()
                    .status(OrderStatus.DRAFT)
                    .totalAmount(0.0)
                    .user(user)
                    .orderItems(new ArrayList<>())
                    .build();
        }
        OrderItem orderItem = OrderItem.builder()
                .order(existingOrder)
                .price(product.getPrice())
                .quantity(addToOrderDTO.getQuantity())
                .product(product)
                .build();
        existingOrder.getOrderItems().add(orderItem);
        if(product.getStock() < orderItem.getQuantity()){
            //
        }

        double totalItemPrice = product.getPrice()*orderItem.getQuantity();
        existingOrder.setTotalAmount(existingOrder.getTotalAmount() + totalItemPrice);
        existingOrder = orderRepo.save(existingOrder);
        product.setStock(product.getStock()-orderItem.getQuantity());

        OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
        orderDetailDTO.setOrderId(existingOrder.getId());
        orderDetailDTO.setOrderTotalPrice(existingOrder.getTotalAmount());
        List<OrderItemDTO> orderItemDTOList = new ArrayList<>();
        for (OrderItem orderItem1 : existingOrder.getOrderItems()){
            orderItemDTOList.add(OrderItemDTO.mapOrderItemToDTO(orderItem1));
        }
        orderDetailDTO.setOrderItems(orderItemDTOList);
        return orderDetailDTO;
    }

    public ResponseDTO submitOrder(Long id){
        Order order = orderRepo.findById(id).get();
        ResponseDTO responseDTO = new ResponseDTO();
        if(order.getStatus().equals(OrderStatus.DRAFT)){
            order.setStatus(OrderStatus.PLACED);
            orderRepo.save(order);
            responseDTO.setMsg("Order Placed");
            responseDTO.setStatusCode("123-OP");
            /*
            Trigger Email to seller
            Seller Accept Order with Accept API
             */
        }
        else {
            responseDTO.setMsg("Failed: The Order is not in DRAFT State");
            responseDTO.setStatusCode("145-OS");
        }
        return responseDTO;
    }
}
