package org.firstinspires.ftc.teamcode.Sistemas.Movimentacao;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Classe responsável pelo controle do sistema de movimentação do robô usando dois controles.
// Implementa controle arcade drive com velocidade ajustável via bumpers.
// Similar ao Andar1Controle, mas otimizado para uso com dois gamepads.
public class Andar2Controles {
    // Motores de tração do robô
    DcMotor motorRight, motorLeft;
    // Velocidade base do robô (pode ser alterada pelos bumpers)
    double speed = 0.5; // velocidade padrão

    // Construtor da classe - inicializa os motores usando o hardware configurado.
    public Andar2Controles(HardwareMap hardwareMap) {
        // obtém as referências dos motores no hardware
        motorLeft = hardwareMap.get(DcMotor.class, "motor0");
        motorRight = hardwareMap.get(DcMotor.class, "motor1");
    }

    // Controla o movimento do robô baseado nas entradas do gamepad.
    // Usa controle arcade drive: left stick Y para frente/trás, left stick X para giro.
    public void control(Gamepad gamepad1) {
        // troca a velocidade entre reduzida e máxima conforme os bumpers
        if (gamepad1.left_bumper) speed = 0.5;
        else if (gamepad1.right_bumper) speed = 1;

        // tentativa de rampa progressiva (não funciona tão bem)
        for (double i = 0; i == speed; i += .05) {
            motorLeft.setPower((gamepad1.left_stick_y * -1 + gamepad1.left_stick_x) * i);
            motorRight.setPower((gamepad1.left_stick_y - gamepad1.left_stick_x * -1) * i);
        }

        // aplicação final da potência com a velocidade atual usando arcade drive
        motorLeft.setPower((gamepad1.left_stick_y * -1 + gamepad1.left_stick_x) * speed);
        motorRight.setPower((gamepad1.left_stick_y - gamepad1.left_stick_x * -1) * speed);
    };
}
