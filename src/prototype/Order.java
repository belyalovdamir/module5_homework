package prototype;
import java.util.ArrayList;
import java.util.List;

public class Order implements Cloneable {
    private List<Product> products=new ArrayList<>();
    private List<Discount> discounts=new ArrayList<>();
    private double deliveryCost;
    private String paymentMethod;
    public List<Product> getProducts(){return products;}
    public List<Discount> getDiscounts(){return discounts;}
    public double getDeliveryCost(){return deliveryCost;}
    public String getPaymentMethod(){return paymentMethod;}
    public void setDeliveryCost(double deliveryCost){this.deliveryCost=deliveryCost;}
    public void setPaymentMethod(String paymentMethod){this.paymentMethod=paymentMethod;}
    public Order clone(){
        try{
            Order copy=(Order)super.clone();
            copy.products=new ArrayList<>();
            for(Product p:products)copy.products.add(p.clone());
            copy.discounts=new ArrayList<>();
            for(Discount d:discounts)copy.discounts.add(d.clone());
            return copy;
        }catch(CloneNotSupportedException e){
            throw new RuntimeException("((Клонирование не поддерживается))");
        }
    }
}