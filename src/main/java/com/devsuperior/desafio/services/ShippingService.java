package com.devsuperior.desafio.services;

import com.devsuperior.desafio.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private double shippingCost;

    public double shipment(Order order){

        if(order.getBasic() < 100.0){
            shippingCost =  20.0;
        }else if (order.getBasic() > 100.0 && order.getBasic() < 200.0) {
            shippingCost =  12.0;
        }else if(order.getBasic() > 200.0){
            shippingCost = 0;
        }
        return shippingCost;
    }

}
