package org.firstinspires.ftc.teamcode.Sistemas.Elevador;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Classe responsável pelo controle do sistema de elevação do robô usando dois controles.
// Similar ao Eleva1Controle, mas otimizado para uso com gamepad2.
// Controla o motor do elevador através do gatilho esquerdo do segundo gamepad.
public class Eleva2Controles {
    // Referência ao motor do elevador
    DcMotor motorElevator; // referência ao motor do elevador

    // Construtor da classe - inicializa o motor do elevador.
    public Eleva2Controles(HardwareMap hardwareMap) {
        // obtém o motor configurado como "motor3" no hardware
        motorElevator = hardwareMap.get(DcMotor.class, "motor3");
    }

    // Controla o elevador baseado no gatilho esquerdo do gamepad2.
    // O motor está fisicamente invertido, por isso multiplicamos por -1.
    public void Controlar(Gamepad gamepad2) {
        // aplica potência proporcional ao gatilho esquerdo
        // multiplicado por -1 pois o motor está invertido fisicamente
        motorElevator.setPower(gamepad2.left_trigger * -1);
    }
}
