package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

// Classe responsável pelo modo autônomo do robô começando a partir da cesta.
@Autonomous(name="Auto Cesta")
public class AutonomoCesta extends LinearOpMode {
    // Declaração dos motores utilizados no robô
    DcMotorEx motorLauncher, motorElevator, motorRight, motorLeft;

    @Override
    public void runOpMode() {
        // Mapeamento dos motores - associa as variáveis aos motores físicos configurados no hardware
        motorLeft = hardwareMap.get(DcMotorEx.class, "motor0");
        motorRight = hardwareMap.get(DcMotorEx.class, "motor1");
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorElevator = hardwareMap.get(DcMotorEx.class, "motor3");

        // Reset de encoders dos motores de tração - zera a contagem de ticks dos encoders
        motorLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motorRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Coloca todos para usar o encoder (menos launcher e elevator que só precisam de power)
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Inverte motores necessários - corrige a direção dos motores para que "frente" seja coerente
        motorRight.setDirection(DcMotor.Direction.REVERSE);
        motorLauncher.setDirection(DcMotor.Direction.REVERSE);

        // Aguarda o início do modo autônomo pelo driver station
        waitForStart();

        // Verifica se foi solicitado parar o programa
        if (isStopRequested()) return;

        // ROTINA AUTÔNOMA
        moveTicks(-2600, -2600, .9); // Retrocede até o meio do box - move ambos os motores para trás
        launcherOn(.7); // Liga o lançador - ativa o motor do lançador com potência 0.7
        sleep(2000); // Espera chegar em uma velocidade alta - pausa por 2 segundos
        elevatorUp(-.9); // Liga o elevador para soltar o primeiro artefato ser lançado - empurra os artefatos para frente
        sleep(2000); // Espera o artefato ser arremessado eo lançador recuperar a velocidade - pausa por 2 segundos
        launcherOn(.7);// Mantém o lançador girando mais leve - mantém potência no lançador
        elevatorStop(); // Para o elevador - desliga o motor do elevador
        // Lançamento do artefato usando inércia - sequência de movimentos para lançar
        moveTicks(550, 550, 1);   // Movimento para frente
        moveTicks(-350, -350, 1); // Movimento para trás
        moveTicks(370, -370, 1);  // Inclinação para a direção da cesta (um motor para frente, outro para trás)
        moveTicks(880, 880, 1);   // Movimento para frente
        launcherOff(); // Desliga o lançador ao terminar o lançamento
    }

    // FUNÇÕES

    // Controla a potência dos motores de tração esquerda e direita.
    public void drive(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    // Move o robô uma distância específica usando encoders (ticks). O robô se move até que os motores atinjam as posições alvo.
    public void moveTicks(int leftTicks, int rightTicks, double power) {
        // Calcula as posições alvo somando os ticks atuais com os desejados
        int targetLeft = motorLeft.getCurrentPosition() + leftTicks;
        int targetRight = motorRight.getCurrentPosition() + rightTicks;

        // Define as posições alvo para os motores
        motorLeft.setTargetPosition(targetLeft);
        motorRight.setTargetPosition(targetRight);

        // Muda o modo para mover até a posição alvo
        motorLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        motorRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        // Aplica a potência aos motores
        motorLeft.setPower(power);
        motorRight.setPower(power);

        // Espera até chegar no alvo - loop que aguarda os motores terminarem o movimento
        while (opModeIsActive() && (motorLeft.isBusy() || motorRight.isBusy())) {
            idle(); // Permite que outras tarefas do sistema operacional sejam executadas
        }

        // Para os motores após alcançar o alvo
        stopDrive();

        // Volta para RUN_USING_ENCODER para permitir controle manual posterior
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Interrompe o movimento dos motores de tração, definindo potência zero.
    public void stopDrive() {
        motorLeft.setPower(0);
        motorRight.setPower(0);
    }

    // Ativa o lançador com uma potência específica.
    power Potência do motor do lançador (0 a 1)
    public void launcherOn(double power) { motorLauncher.setPower(power); }

    // Desliga o lançador, definindo potência zero.
    public void launcherOff() { motorLauncher.setPower(0); }

    // Calcula e retorna as RPM (rotações por minuto) reais do lançador.
    // O motor tem 28 ticks por revolução, então convertemos para RPM.
    // retorna o RPM do motor do lançador
    public double Rpm() {
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    // Ativa o elevador para subir com uma potência específica.
    public void elevatorUp(double power) { motorElevator.setPower(power); }

    // Para o elevador, definindo potência zero.
    public void elevatorStop() { motorElevator.setPower(0); }
}
