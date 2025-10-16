package es.ies.claudiomoyano.dam2.pmdm.seleccionasignaturas;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private final String [] asignaturas = new String[]{"Programación", "BBDD", "PMDM", "Acceso a datos", "PSYP"};

    private Spinner spinnerArrayJava, spinnerArrayXML;
    private ListView listViewJava;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinnerArrayJava = findViewById(R.id.spinnerAsignaturas);
        spinnerArrayXML = findViewById(R.id.spinnerAsignaturasXML);

        listViewJava = findViewById(R.id.listViewAsignaturas);

        //Para array definido
        ArrayAdapter<String> adaptadorJavaSpinner = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, asignaturas);


        //Para array en el xml de values
        ArrayAdapter<CharSequence> adaptadorXMLSpinner = ArrayAdapter.createFromResource(this, R.array.asignaturasXML, android.R.layout.simple_spinner_dropdown_item);

        ArrayAdapter<String> adaptadorJavaListView = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1 ,asignaturas);

        spinnerArrayJava.setAdapter(adaptadorJavaSpinner);
        spinnerArrayXML.setAdapter(adaptadorXMLSpinner);

        listViewJava.setAdapter(adaptadorJavaListView);

        spinnerArrayJava.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this, "Selecionado algo "+parent.getAdapter().getItem(position), Toast.LENGTH_LONG).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        listViewJava.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this, "Seleccionado "+parent.getAdapter().getItem(position), Toast.LENGTH_LONG).show();
            }
        });
    }
}