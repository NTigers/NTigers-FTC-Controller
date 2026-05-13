package org.firstinspires.ftc.teamcode.Sistemas.Canhao;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Gamepad;

// Classe responsável pelo controle do sistema de lançamento (canhão) do robô usando um controle.
// Permite controle preciso da velocidade do lançador através do gatilho direito,
// com ajustes finos via botões Y e A, e sistema de freio automático.
public class Canhao1Controle {
    // Motor do lançador
    DcMotorEx motorLauncher;
    // Velocidade base do lançador (negativa porque o motor foi montado ao contrário)
    double launcherSpeed = -.7;  // velocidade base (negativa porque o motor foi montado ao contrário)

    // Construtor da classe - inicializa o motor do lançador.
    public Canhao1Controle(HardwareMap hardwareMap) {
        // pega o motor do config e usa encoder pra poder medir velocidade
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorLauncher.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }

    // Calcula e retorna as RPM (rotações por minuto) do motor do lançador.
    // retorna o RPM do motor do lançador
    public double Rpm() {
        // retorna a conversão de ticks/seg para RPM (28 = ticks por volta)
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    // Retorna a velocidade atual configurada para o lançador.
    // retorna Velocidade configurada do lançador
    public double Potencia() {
        // retorna o valor da potência potência
        return launcherSpeed;
    }

    // Controla o lançador baseado nas entradas do gamepad.
    // Usa right_trigger para potência, Y/A para ajustes finos, back para potência máxima.
    // Inclui sistema de freio automático quando o gatilho é solto.
    public void Controlar(Gamepad gamepad1) {

        // ajusta a velocidade com Y (diminuir) e A (aumentar)
        if (gamepad1.yWasPressed()) launcherSpeed -= .05;
        else if (gamepad1.aWasPressed()) launcherSpeed += .05;

        // trava limite da velocidade entre -1 e 0
        if (launcherSpeed < -1) launcherSpeed = -1;
        else if (launcherSpeed > 0) launcherSpeed = 0;

        // aplica a potência multiplicada pelo gatilho (0 a 1)
        motorLauncher.setPower(gamepad1.right_trigger * launcherSpeed);

        if (gamepad1.back) motorLauncher.setPower(1);

        // freio: se o gatilho soltar e o motor ainda estiver girando para trás, dá power 1 para dar ré e parar o motor
        if (gamepad1.right_trigger == 0 && !gamepad1.back)
            if (motorLauncher.getVelocity() < 0)
                motorLauncher.setPower(1);
    }
}
