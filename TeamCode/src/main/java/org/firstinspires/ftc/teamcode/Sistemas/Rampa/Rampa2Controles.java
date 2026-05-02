package org.firstinspires.ftc.teamcode.Sistemas.Rampa;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Rampa2Controles {
    Servo servo;
    double angulo = 0; // variável usada como posição

    public Rampa2Controles(HardwareMap hardwareMap) {
        // obtém o servo configurado como "servo" no hardware
        servo = hardwareMap.get(Servo.class, "servo");
        // define a posição inicial do servo
        servo.setPosition(angulo);
    }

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
