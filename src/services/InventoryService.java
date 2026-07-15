package services;

import models.Stocks;
import utils.IdGenerator;

import java.math.BigDecimal;
import java.util.*;

public class InventoryService {

    private List<Stocks> stocks = new ArrayList<>();

    private Set<String> categories = new HashSet<>();

    private Map<String, Stocks> stocksMap = new HashMap<>();


   private final  IdGenerator idGenerator = new IdGenerator();



    public void addStock(Stocks stock){

        String stockId = idGenerator.generateStockCounter();

        stock.setStockId(stockId);

        if(stocksMap.containsKey(stock.getStockId())){
            throw new IllegalArgumentException("stockId already exist");

        }

        stocks.add(stock);


        stocksMap.put(stock.getStockId(), stock);

    }





    public void findStockById(String stockId){

        if(!stocksMap.containsKey(stockId)){

            System.out.println("stock not found");
            return;
        }


       Stocks stock = stocksMap.get(stockId);
        System.out.println(stock);
    }



    public void viewStocks(){

        if(stocks.isEmpty()){
            System.out.println("stock not found");
            return;
        }

        for (Stocks stock : stocks){
            System.out.println(stock);
        }
    }


    public void removeStock(String stockId){

            if(!stocksMap.containsKey(stockId)){
                throw new IllegalArgumentException("stock not found");
            }

            Stocks stock =  stocksMap.get(stockId);

            stocksMap.remove(stock);

            stocks.remove(stock);



        System.out.println("removed sucessfully");
    }


    public  void updateStock(String stockId, String productName, BigDecimal price, int quantity){
        if(!stocksMap.containsKey(stockId)){
            throw new IllegalArgumentException("stockId not found");
        }

        Stocks stock = stocksMap.get(stockId);

        stock.setProductName(productName);
        stock.setPrice(price);
        stock.setQuantity(quantity);



    }





}
