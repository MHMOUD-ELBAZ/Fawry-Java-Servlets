package entities;

import lombok.*;

import java.util.UUID;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@ToString
public class Product {
    @NonNull private UUID id;
    @NonNull private String name;
    private float price;
    private int quantity;
}