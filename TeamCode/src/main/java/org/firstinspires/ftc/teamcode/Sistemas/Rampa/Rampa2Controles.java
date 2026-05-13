package org.firstinspires.ftc.teamcode.Sistemas.Rampa;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

// Classe responsável pelo controle do servo da rampa do robô usando dois controles.
// Similar ao Rampa1Controle, mas otimizado para uso com gamepad2.
// Permite ajuste fino da posição da rampa através dos botões X e B do segundo gamepad.
public class Rampa2Controles {
    // Servo da rampa
    Servo servo;
    // Variável que armazena a posição/ângulo atual do servo
    double angulo = 0; // variável usada como posição

    // Construtor da classe - inicializa o servo da rampa.
    public Rampa2Controles(HardwareMap hardwareMap) {
        // obtém o servo configurado como "servo" no hardware
        servo = hardwareMap.get(Servo.class, "servo");
        // define a posição inicial do servo
        servo.setPosition(angulo);
    }

    // Controla a posição da rampa baseado nos botões X e B do gamepad2.
    // X incrementa o ângulo, B decrementa. Sistema de inversão automática nos limites.
    // retorna Posição atual do servo (0.0 a 1.0)
    public double Controlar(Gamepad gamepad2) {
        // incremento quando X está pressionado
        if (gamepad2.x) {
            servo.setPosition(angulo);
            angulo++;

            // inversão de direção quando atinge 360
            if (angulo == 360) angulo *= -1;
        }
        // decremento quando B está pressionado
        else if (gamepad2.b) {
            servo.setPosition(angulo);
            angulo--;

            // inversão ao atingir limite negativo
            if (angulo == -360) angulo *= -1;
        }
        // retorna a posição atual do servo
        return servo.getPosition();
    }
}
