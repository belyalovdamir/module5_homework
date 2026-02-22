package prototype;
public class Discount implements Cloneable {
    private String description;
    private double amount;

    public Discount(String description,double amount){
        this.description=description;
        this.amount=amount;
    }
    public String getDescription(){return description;}
    public double getAmount(){return amount;}
    public void setDescription(String description){this.description=description;}
    public void setAmount(double amount){this.amount=amount;}
    public Discount clone(){
        try{
            return (Discount)super.clone();
        }catch(CloneNotSupportedException e){
            throw new RuntimeException("((Клонирование не поддерживается))");
        }
    }
}