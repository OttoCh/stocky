import lombok.AllArgsConstructor
import lombok.Data

@Data
@AllArgsConstructor
data class Sample(
    val id: Long? = null,
    val name: String,
    val email: String,
    val age: Int? = null
)