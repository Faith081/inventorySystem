package models;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;


public class Stocks {

    private String productName;
    private String stockId;
    private BigDecimal price;
    private int quantity;
    LocalDate localDate = LocalDate.now();





    public String getProductName(){
        return productName;
    }


    public String getStockId(){
        return stockId;
    }


    public BigDecimal getPrice(){
        return price;
    }


    public int getQuantity(){
        return quantity;
    }

    public LocalDate getDate(){
        return localDate;
    }




    public void setProductName(String productName){
        if(productName.isEmpty()){
            throw new IllegalArgumentException("Product name cannot be empty");

        }else {

            this.productName = productName;
        }

    }


    public void setStockId(String stockId){
        if(stockId.isEmpty()){

            throw new IllegalArgumentException("stockId is required");
        }else {
            this.stockId = stockId;
        }
    }



    public void setPrice(BigDecimal price){
        if(price == null){
         throw new ArithmeticException("price cannot be null");
        };

        if(price.compareTo(price.ZERO) < 0){
            throw new ArithmeticException("price cannot be a negative number");

        }


        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }




    public void  setQuantity(int quantity){
        if(quantity < 0){
            throw new IllegalArgumentException("quantity is required");
        }else {

            this.quantity = quantity;
        }
    }



    public void setLocalDate(){
        this.localDate = LocalDate.now();

    }

    @Override
    public String toString() {
        return "Stock ID: " + stockId +
                "\nProduct Name: " + productName +
                "\nPrice: " + price +
                "\nQuantity: " + quantity +
                "\nDate: " + localDate;
    }

}
