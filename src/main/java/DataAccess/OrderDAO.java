package DataAccess;

import Model.Order;

import java.util.List;

public class OrderDAO extends AbstractDAO<Order> {
    public OrderDAO() {
        super();
    }

    @Override
    public List<Order> findAll() {
        return super.findAll();
    }

    @Override
    public Order findById(int id) {
        return super.findById(id);
    }

    @Override
    public Order insert(Order order) {
        return super.insert(order);
    }

    @Override
    public Order update(Order order) {
        return super.update(order);
    }

    @Override
    public void delete(Order order) {
        super.delete(order);
    }
}
