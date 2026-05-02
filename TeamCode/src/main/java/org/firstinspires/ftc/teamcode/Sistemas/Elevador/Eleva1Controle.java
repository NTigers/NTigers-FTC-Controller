package org.firstinspires.ftc.teamcode.Sistemas.Elevador;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Eleva1Controle {
    DcMotor motorElevator; // referência ao motor do elevador

    public Eleva1Controle(HardwareMap hardwareMap) {
        // obtém o motor configurado como "motor3" no hardware
        motorElevator = hardwareMap.get(DcMotor.class, "motor3");
    }

    public void Controlar(Gamepad gamepad1) {
        // aplica potência proporcional ao gatilho esquerdo
        // multiplicado por -1 pois o motor está invertido fisicamente
        motorElevator.setPower(gamepad1.left_trigger * -1);
    }
}
