package com.lcwd.mvc.SpringMvcProject.controllers;


import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/*QueryParam send data from url  => @RequestParam
* http://localhost:9090/getProduct?ProductName=phone&productId=123&productRating=4
* @PathVariable ->
* http://localhost:9090/checkProduct/1234/samsungMobile/12
 */
@RestController
public class ProductController {
    Logger logger = LoggerFactory.getLogger(ProductController.class);
    @GetMapping("/checkProduct")
    public String getProduct(@RequestParam("ProductName")String name,
                             @RequestParam("productRating")int rating,
                             @RequestParam("productId")int id){

//        System.out.println("ProductName: "+name);
//        System.out.println("ProductRating: " +rating);
//        System.out.println("ProductId: "+id);
//
//        logger.error("ProductName {} " ,name);
//        logger.error("ProductName {} " ,id);
//        logger.error("ProductName {}", rating);
        return "This is testing url for a product";





    }
    @RequestMapping("/checkProduct/{productId}/{productName}/{productRating}")
    public  String checkProduct(
            @PathVariable("productId")int id,
            @PathVariable String productName,
            @PathVariable int productRating
    ){
        logger.error("ProductName {} {} " ,productName, "Testing argument");
        logger.warn("ProductName {} " ,id);
        logger.info("ProductName {}", productRating);
        logger.debug("This is testing for debug");
        return "this is checking the concept of path variable";
    }
}
