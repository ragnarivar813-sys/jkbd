package org.example.client;

import proxy.Porduct;
import proxy.ProductWS;
import proxy.ProductWebService;

import java.util.List;

public class ClientWS {
    public static void main(String[] args) {
        ProductWebService proxy = new ProductWS().getProductWebServicePort();
        System.out.println(proxy.sellingPrice(430.00)); ;
        System.out.println("-------");
        Porduct product= proxy.getProduct(  4) ;
        System. out. println (product.getName() ) ;
        System. out. println(product.getPrice()) ;
        System.out.println("-------");
        List<Porduct> porducts = proxy.porductList();
        porducts.forEach(porduct -> {
            System.out.println(porduct.getName());
            System.out.println(porduct.getPrice());
        });

    }
}
