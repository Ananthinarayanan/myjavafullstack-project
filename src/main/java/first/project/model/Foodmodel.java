package first.project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "foodorders")
public class Foodmodel {

    @Id
    private String id;

    private String name;
    private String phone;
    private int quantity;

    public Foodmodel() {}

    public Foodmodel(String name, String phone, int quantity) {
        this.name = name;
        this.phone = phone;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}