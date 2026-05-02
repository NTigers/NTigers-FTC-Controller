package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Autonomous(name="Auto Cesta")
public class AutonomoCesta extends LinearOpMode {
    DcMotorEx motorLauncher, motorElevator, motorRight, motorLeft;

    @Override
    public void runOpMode() {
        // Mapeamento dos motores
        motorLeft = hardwareMap.get(DcMotorEx.class, "motor0");
        motorRight = hardwareMap.get(DcMotorEx.class, "motor1");
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorElevator = hardwareMap.get(DcMotorEx.class, "motor3");

        // Reset de encoders dos motores de tração
        motorLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motorRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Coloca todos para usar o encoder (menos launcher e elevator que só precisam de power)
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Inverte motores necessários
        motorRight.setDirection(DcMotor.Direction.REVERSE);
        motorLauncher.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();

        if (isStopRequested()) return;

        // ROTINA AUTÔNOMA
        moveTicks(-2600, -2600, .9); // Avança até o meio do box
        launcherOn(.7); // Liga o lançador
        sleep(2000); // Espera chegar em uma velocidade alta
        elevatorUp(-.9); // Sobe o elevador para soltar o primeiro artefato ser lançado
        sleep(2000); // Espera o lançador recuperar a velocidade
        launcherOn(.7);// Mantém o lançador girando mais leve
        elevatorStop(); // Para o elevador
        // Lançamento do artefato usando inércia
        moveTicks(550, 550, 1);
        moveTicks(-350, -350, 1);
        moveTicks(370, -370, 1);
        moveTicks(880, 880, 1);
        launcherOff(); // Desliga o lançador
    }

    // FUNÇÕES

    // Controle dos motores
    public void drive(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    // Movimento com ticks usando encoder
    public void moveTicks(int leftTicks, int rightTicks, double power) {
        int targetLeft = motorLeft.getCurrentPosition() + leftTicks;
        int targetRight = motorRight.getCurrentPosition() + rightTicks;

        motorLeft.setTargetPosition(targetLeft);
        motorRight.setTargetPosition(targetRight);

        motorLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        motorRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        motorLeft.setPower(power);
        motorRight.setPower(power);

        // Espera até chegar no alvo
        while (opModeIsActive() && (motorLeft.isBusy() || motorRight.isBusy())) {
            idle();
        }

        stopDrive();

        // Volta para RUN_USING_ENCODER
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Interrompe    a tração
    public void stopDrive() {
        motorLeft.setPower(0);
        motorRight.setPower(0);
    }

    // Lançador
    public void launcherOn(double power) { motorLauncher.setPower(power); }
    public void launcherOff() { motorLauncher.setPower(0); }

    // Retorna RPM real do lançador (motor 28 ticks/rev)
    public double Rpm() {
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    // Elevador
    public void elevatorUp(double power) { motorElevator.setPower(power); }
    public void elevatorStop() { motorElevator.setPower(0); }
}
