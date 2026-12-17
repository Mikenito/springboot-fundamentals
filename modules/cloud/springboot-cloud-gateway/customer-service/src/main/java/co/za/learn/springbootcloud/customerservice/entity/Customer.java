package co.za.learn.springbootcloud.customerservice.entity;

public record Customer(int id, String name, String email, boolean active) {
}
