package programmer.zaman.now.data;

import java.util.Objects;

public class Product {

    public String name;
    public int price;

    public Product(String name, int price){
        this.name = name;
        this.price = price;
    }

    public String toString(){
        return "Product name : "+ name + ", price : " + price;
    }

//    public boolean equals(Object o){
//        if(o == this){
//            return true;
//        }
//
//        if(!(o instanceof Product)){
//            return false;
//        }
//
//        Product product = (Product) o;
//
//        if(this.price != product.price){
//            return false;
//        }
//
//        if(this.name != null){
//            return this.name.equals(product.name);
//        } else {
//            return product.name == null;
//        }
//    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Product product)) return false;

        return price == product.price && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + price;
        return result;
    }
}
