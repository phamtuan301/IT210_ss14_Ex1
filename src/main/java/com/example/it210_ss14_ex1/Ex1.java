package com.example.it210_ss14_ex1;

import org.springframework.core.annotation.Order;

public class Ex1 {
    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {

            tx = session.beginTransaction();


            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Không tìm thấy đơn hàng");
            }


            Wallet wallet = session.get(Wallet.class, walletId);
            if (wallet == null) {
                throw new RuntimeException("Không tìm thấy ví");
            }


            if (wallet.getBalance() < totalAmount) {
                throw new RuntimeException("Ví không đủ tiền");
            }


            order.setStatus("PAID");
            wallet.setBalance(wallet.getBalance() - totalAmount);

            session.update(order);
            session.update(wallet);


            tx.commit();

        } catch (Exception e) {
           
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("Lỗi hệ thống: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
