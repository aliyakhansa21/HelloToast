import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.hellotoast.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var number = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            // Menampilkan angka awal
            txtNumber.text = number.toString()

            // Menambahkan fungsionalitas untuk tombol COUNT
            btnCount.setOnClickListener {
                number++
                txtNumber.text = number.toString()
            }

            // Menambahkan fungsionalitas untuk tombol TOAST
            btnToast.setOnClickListener {
                Toast.makeText(this@MainActivity, "Count $number", Toast.LENGTH_SHORT).show()
            }
        }
    }
}