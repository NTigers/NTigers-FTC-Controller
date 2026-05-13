package org.firstinspires.ftc.teamcode.Sistemas.Canhao;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Classe responsável pelo controle do sistema de lançamento (canhão) do robô usando dois controles.
// Similar ao Canhao1Controle, mas otimizado para uso com gamepad2.
// Usa bumpers para ajustes finos e gatilho direito para controle de potência.
public class Canhao2Controles {
    // Motor do lançador
    DcMotorEx motorLauncher;
    // Velocidade base do lançador (negativa porque o motor foi montado ao contrário)
    double launcherSpeed = -.7; // velocidade base (negativa porque o motor foi montado ao contrário)

    // Construtor da classe - inicializa o motor do lançador.
    public Canhao2Controles(HardwareMap hardwareMap) {
        // pega o motor do config e usa encoder pra medir velocidade
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorLauncher.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }

    // Calcula e retorna as RPM (rotações por minuto) do motor do lançador.
    // @retorna RPM do motor do lançador
    public double Rpm() {
        // retorna a conversão de ticks/seg para RPM (28 = ticks por volta)
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    // Retorna a velocidade atual configurada para o lançador.
    // @retorna Velocidade configurada do lançador
    public double Potencia() {
        // retorna o valor atual da potência
        return launcherSpeed;
    }

    // Controla o lançador baseado nas entradas do gamepad2.
    // Usa bumpers para ajustes finos, right_trigger para potência, back para potência máxima.
    // Inclui sistema de freio automático quando o gatilho é solto.
    public void Controlar(Gamepad gamepad2) {

        // ajusta velocidade nos bumpers: RB diminui, LB aumenta
        if (gamepad2.rightBumperWasPressed()) launcherSpeed -= .05;
        else if (gamepad2.leftBumperWasPressed()) launcherSpeed += .05;

        // limita velocidade entre -1 e 0
        if (launcherSpeed < -1) launcherSpeed = -1;
        else if (launcherSpeed > 0) launcherSpeed = 0;

        // aplica potência multiplicada pelo gatilho (0 a 1)
        if (gamepad2.right_trigger != 0) motorLauncher.setPower(gamepad2.right_trigger * launcherSpeed);

        if (gamepad2.back) motorLauncher.setPower(1);

        // freio: se soltou o gatilho e o motor ainda tá girando pra trás, manda power 1 pra travar
        if (gamepad2.right_trigger == 0 && !gamepad2.back)
            if (motorLauncher.getVelocity() < 0)
                motorLauncher.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
    }
}
