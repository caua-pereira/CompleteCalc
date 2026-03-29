package com.example.completecalc;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private boolean acabou_de_calcular = false;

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
    }

    private void limparVisor(EditText visor){
        visor.setText("");
        acabou_de_calcular = false;
    }

    private void apagarCaractere(EditText visor) {
        String texto_visor = visor.getText().toString();
        if(texto_visor.isEmpty())
            visor.setText("");
        else
            visor.setText(texto_visor.substring(0, texto_visor.length() - 1));
    }

    private void input(EditText visor, String valor) {
        String texto_visor = visor.getText().toString();

        if(texto_visor.equals("ERROR") || acabou_de_calcular) {
            limparVisor(visor);
            texto_visor = ""; // apaga o texto local
        }

        String novo_visor = texto_visor + valor;
        visor.setText(novo_visor);
    }

    private boolean podeInserirPonto(EditText visor) {
        String texto_visor = visor.getText().toString();

        // caso onde o primeiro input é um ponto
        if(texto_visor.isEmpty()) {
            input(visor, "0."); // não está na especificação mas como é simples decidi deixar, como numa calculadora comum
            return false;
        }

        // verificar se o último caracter é um operador
        char ultimo = texto_visor.charAt(texto_visor.length() - 1);
        if(ultimo == '+' || ultimo == '-' || ultimo == 'x' || ultimo == '/') {
            input(visor, "0.");
            return false;
        }

        // verifica se o último caractere já é um ponto
        if(ultimo == '.') {
            return false;
        }

        // encontra o início do último número
        int ultimo_operador = -1;
        for(int i = texto_visor.length() - 1; i >= 0; i--) {
            char c = texto_visor.charAt(i);
            if(c == '+' || c == '-' || c == 'x' || c == '/') {
                ultimo_operador = i;
                break;
            }
        }
        String ultimo_numero = texto_visor.substring(ultimo_operador + 1);

        // se o último número já contém um ponto, não insere outro
        if(ultimo_numero.contains(".")) {
            return false;
        }
        return true;
    }

    private boolean podeInserirOperador(EditText visor, String operador) {
        String texto_visor = visor.getText().toString();

        if(acabou_de_calcular) {
            acabou_de_calcular = false;
        }

        // caso onde o primeiro input é um operador
        if(texto_visor.isEmpty()) {
            if(operador.equals("-")) {
                input(visor, "-");
                return  false;
            }
            return false;
        }

        // caso caractere anterior seja um operador
        char ultimo_char = texto_visor.charAt(texto_visor.length() - 1);
        if(ultimo_char == '+' || ultimo_char == '-' || ultimo_char == 'x' || ultimo_char == '/') {
            return false;
        }

        // caso operador depois de um ponto
        if(ultimo_char == '.') {
            return false;
        }

        // caso já tenha outro operador, obrigado pela simplificação professor :)
        for(int i = 1; i < texto_visor.length(); i++) { // não conta o "-" se o primeiro for negativo
            char c = texto_visor.charAt(i);
            if(c == '+' || c == '-' || c == 'x' || c == '/') {
                return false;
            }
        }
        return true;
    }
    private void igual(EditText visor) {
        String texto_visor = visor.getText().toString();
        char operador = 0;
        int pos = -1;
        String erro = "ERROR";

        if (texto_visor.isEmpty() || texto_visor.equals("ERROR")) return;

        // procura o operador no meio da equação
        for(int i = 1; i < texto_visor.length(); i++) { // não conta o "-" se o primeiro for negativo
            operador = texto_visor.charAt(i);
            if(operador == '+' || operador == '-' || operador == 'x' || operador == '/') {
                pos = i;
                break;
            }
        }
        if(pos == -1) return;

        String str_num1 = texto_visor.substring(0, pos);
        String str_num2 = texto_visor.substring(pos + 1);

        if(str_num2.isEmpty()) return; // caso ainda não tenha o num2

        double num1 = Double.parseDouble(str_num1);
        double num2 = Double.parseDouble(str_num2);

        double resultado = 0;
        switch (operador) {
            case '+':
                resultado = (num1 + num2);
                acabou_de_calcular = true;
                break;
            case '-':
                resultado = (num1 - num2);
                acabou_de_calcular = true;
                break;
            case 'x':
                resultado = (num1 * num2);
                acabou_de_calcular = true;
                break;
            case '/':
                if(num2 == 0) {
                    visor.setText(erro);
                    return;
                } else {
                    resultado = (num1 / num2);
                    acabou_de_calcular = true;
                }
                break;
        }
        String saida = (resultado == (long) resultado) ? String.valueOf((long) resultado) : String.valueOf(resultado);
        visor.setText(saida);
    }

    public void acaoBotao(View v) {
        EditText visor = findViewById(R.id.edit_text_visor);
        String tag = v.getTag().toString();

        switch (tag) {
            case "0":
                input(visor, "0");
                break;
            case "1":
                input(visor, "1");
                break;
            case "2":
                input(visor, "2");
                break;
            case "3":
                input(visor, "3");
                break;
            case "4":
                input(visor, "4");
                break;
            case "5":
                input(visor, "5");
                break;
            case "6":
                input(visor, "6");
                break;
            case "7":
                input(visor, "7");
                break;
            case "8":
                input(visor, "8");
                break;
            case "9":
                input(visor, "9");
                break;
            case "ponto":
                if(podeInserirPonto(visor))
                    input(visor, ".");
                break;
            case "soma":
                if(podeInserirOperador(visor, "+"))
                    input(visor, "+");
                break;
            case "subtracao":
                if(podeInserirOperador(visor, "-"))
                    input(visor, "-");
                break;
            case "multiplicacao":
                if(podeInserirOperador(visor, "x"))
                    input(visor, "x");
                break;
            case "divisao":
                if(podeInserirOperador(visor, "/"))
                    input(visor, "/");
                break;
            case "apagar":
                apagarCaractere(visor);
                break;
            case "limpar":
                limparVisor(visor);
                break;
            case "igual":
                igual(visor);
                break;
        }
    }
}