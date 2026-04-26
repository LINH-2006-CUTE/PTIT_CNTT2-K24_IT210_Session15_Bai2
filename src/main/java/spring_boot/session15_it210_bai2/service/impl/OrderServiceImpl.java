package spring_boot.session15_it210_bai2.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_boot.session15_it210_bai2.model.Order;
import spring_boot.session15_it210_bai2.repository.OrderRepository;

@Service
public class OrderServiceImpl {
    @Autowired
    private OrderRepository orderRepository;

    public String handleCancelOrder(Long orderId) {
        if (orderId == null || orderId <= 0) {
            return "Mã đơn hàng không hợp lệ";
        }

        Order order = (Order) orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return "Đơn hàng không tồn tại";
        }

        if ("DELIVERED".equalsIgnoreCase(order.getStatus())) {
            return "Không thể hủy đơn hàng ";
        }

        orderRepository.cancelOrder(orderId);
        return "Hủy đơn hàng thành công";
    }
}