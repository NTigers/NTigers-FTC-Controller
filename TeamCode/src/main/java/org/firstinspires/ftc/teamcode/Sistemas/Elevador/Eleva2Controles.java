package org.firstinspires.ftc.teamcode.Sistemas.Elevador;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Eleva2Controles {
    DcMotor motorElevator; // referência ao motor do elevador

    public Eleva2Controles(HardwareMap hardwareMap) {
        // obtém o motor configurado como "motor3" no hardware
        motorElevator = hardwareMap.get(DcMotor.class, "motor3");
    }

    public void Controlar(Gamepad gamepad2) {
        // aplica potência proporcional ao gatilho esquerdo
        // multiplicado por -1 pois o motor está invertido fisicamente
        motorElevator.setPower(gamepad2.left_trigger * -1);
    }
}
