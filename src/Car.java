import lombok.*;
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Car{
    private String model;
    @EqualsAndHashCode.Include
    private String brand;
    private int year;
    private int price;
    private String color;
    private int quantity;
}
