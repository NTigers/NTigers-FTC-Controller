package org.firstinspires.ftc.teamcode.Sistemas.Elevador;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Gamepad;

// Classe responsável pelo controle do sistema de elevação do robô usando um controle.
// Controla o motor do elevador através do gatilho esquerdo do gamepad,
// permitindo subir e descer o mecanismo de lançamento
public class Eleva1Controle {
    // Referência ao motor do elevador
    DcMotor motorElevator; // referência ao motor do elevador

    // Construtor da classe - inicializa o motor do elevador.
    public Eleva1Controle(HardwareMap hardwareMap) {
        // obtém o motor configurado como "motor3" no hardware
        motorElevator = hardwareMap.get(DcMotor.class, "motor3");
    }

    // Controla o elevador baseado no gatilho esquerdo do gamepad.
    // O motor está fisicamente invertido, por isso multiplicamos por -1.
    public void Controlar(Gamepad gamepad1) {
        // aplica potência proporcional ao gatilho esquerdo
        // multiplicado por -1 pois o motor está invertido fisicamente
        motorElevator.setPower(gamepad1.left_trigger * -1);
    }
}
