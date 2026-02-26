/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cart;

import db.OrderDetail;
import db.OrderHeader;
import db.OrderHeaderFacade;
import db.Product;
import db.ProductFacade;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author PHT
 */
public class Cart {

    private Map<Integer, Item> map;

    public Cart() {
        this.map = new HashMap<>();
    }

    public void add(int id, int quantity) throws SQLException {
        Item item = this.map.get(id);
        if (item == null) {
            //neu item chua co trong cart them item moi vao cart
            ProductFacade pf = new ProductFacade();
            Product product = pf.getProduct(id);
            item = new Item(product, quantity);
            map.put(id, item);
        } else {
            //neu item da co trong cart thi chi tang quantity
            item.setQuantity(item.getQuantity() + quantity);
        }
    }

    public void remove(int id) {
        this.map.remove(id);
    }

    public void empty() {
        this.map.clear();
    }

    public void update(int id, int quantity) {
        this.map.get(id).setQuantity(quantity);
    }

    public Collection<Item> getItems() {
        return map.values();
    }

    public double getTotal() {
        double sum = 0;
        for (Item item : map.values()) {
            sum += item.getQuantity() * item.getProduct().getNewPrice();
        }
        return sum;
    }

    public OrderHeader checkout(int customerId)
            throws ClassNotFoundException, SQLException {

        Date date = new Date();

        OrderHeader oh = new OrderHeader();
        oh.setDate(date);
        oh.setStatus("PENDING");
        oh.setCustomerId(customerId);
        oh.setEmployeeId(1);

        
        oh.setTotalAmount(this.getTotal());

        for (Item item : this.getItems()) {
            OrderDetail od = new OrderDetail(
                    item.getProduct().getId(),
                    item.getQuantity(),
                    item.getProduct().getPrice(),
                    item.getProduct().getDiscount()
            );
            oh.add(od);
        }

        OrderHeaderFacade ohf = new OrderHeaderFacade();
        ohf.insert(oh);

        return oh;
    }

}
