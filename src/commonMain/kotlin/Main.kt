import com.waitaminute.security.PasswordGenerator

fun main() {
    val newPassword = PasswordGenerator.generate()
    println("\n[Waitaminute Digital Security - JVM Runner]")
    println("------------------------------")
    println("New Password: $newPassword")
    println("------------------------------\n")
}
