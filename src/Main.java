import java.util.concurrent.*;
import singleton.ConfigurationManager;
import builder.*;
import prototype.*;
public class Main {
    public static void main(String[] args) throws Exception {
        testSingleton();
        testBuilder();
        testPrototype();
    }

    private static void testSingleton() throws Exception {
        ConfigurationManager cfg=ConfigurationManager.getInstance();
        cfg.setSetting("Mode","Debug");
        ExecutorService pool=Executors.newFixedThreadPool(2);
        Callable<Integer> task1=()->System.identityHashCode(ConfigurationManager.getInstance());
        Callable<Integer> task2=()->System.identityHashCode(ConfigurationManager.getInstance());
        Future<Integer> f1=pool.submit(task1);
        Future<Integer> f2=pool.submit(task2);
        System.out.println("Hash1: "+f1.get());
        System.out.println("Hash2: "+f2.get());
        cfg.saveToFile("config.txt");
        cfg.setSetting("Mode","Release");
        cfg.loadFromFile("config.txt");
        System.out.println("Mode: "+cfg.getSetting("Mode"));
        pool.shutdown();
    }
    private static void testBuilder(){
        ReportDirector director=new ReportDirector();
        ReportBuilder textBuilder=new TextReportBuilder();
        director.constructReport(textBuilder,"Заголовок","Содержимое","Подвал");
        System.out.println("\nТекстовый отчет:");
        System.out.println(textBuilder.getReport().render());
        ReportBuilder htmlBuilder=new HtmlReportBuilder();
        director.constructReport(htmlBuilder,"Заголовок","Содержимое","Подвал");
        System.out.println("\nHTML отчет:");
        System.out.println(htmlBuilder.getReport().render());
    }
    private static void testPrototype(){
        Order order1=new Order();
        order1.getProducts().add(new Product("Ноутбук",500000,1));
        order1.getDiscounts().add(new Discount("Скидка",10000));
        order1.setDeliveryCost(2000);
        order1.setPaymentMethod("Карта");
        Order order2=order1.clone();
        order2.setPaymentMethod("Наличные");
        order2.getProducts().get(0).setQuantity(2);
        System.out.println("\nЗаказ1 метод оплаты: "+order1.getPaymentMethod());
        System.out.println("Заказ2 метод оплаты: "+order2.getPaymentMethod());
        System.out.println("Заказ1 количество: "+order1.getProducts().get(0).getQuantity());
        System.out.println("Заказ2 количество: "+order2.getProducts().get(0).getQuantity());
    }
}