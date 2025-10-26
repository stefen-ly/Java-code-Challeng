package co.istad.ex1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ExpireProduct {
    String productName;
    String productCode;
    LocalDate expireDate;

    public ExpireProduct(String productName, String productCode, LocalDate expireDate) {
        this.productName = productName;
        this.productCode = productCode;
        this.expireDate = expireDate;
    }

    public long calculateExpireDate(){
        return ChronoUnit.DAYS.between(expireDate, LocalDate.now());
    }

    public void isProductExpired(){
        long days = calculateExpireDate();
        if(days < 0){
            System.out.println("Product is expired" + Math.abs(days) + " days ago!");
        }
        else if (days == 0){
            System.out.println("Product is expired today ");
        }
        else{
            System.out.println("Product will expired in " + Math.abs(days) + " days");
        }
    }


}
