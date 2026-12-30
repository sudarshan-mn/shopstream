package shopstream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import shopstream.service.ProductService;

@SpringBootApplication
public class ShopstreamApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(ShopstreamApplication.class, args);

     
      
    }
}