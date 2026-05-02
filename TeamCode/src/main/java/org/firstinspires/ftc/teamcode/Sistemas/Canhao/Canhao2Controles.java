package org.firstinspires.ftc.teamcode.Sistemas.Canhao;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Canhao2Controles {
    DcMotorEx motorLauncher;
    double launcherSpeed = -.7; // velocidade base (negativa porque o motor foi montado ao contrário)

    public Canhao2Controles(HardwareMap hardwareMap) {
        // pega o motor do config e usa encoder pra medir velocidade
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorLauncher.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }

    public double Rpm() {
        // retorna a conversão de ticks/seg para RPM (28 = ticks por volta)
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    public double Potencia() {
        // retorna o valor atual da potência
        return launcherSpeed;
    }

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
