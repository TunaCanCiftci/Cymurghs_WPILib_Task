package frc.robot.subsystems;

// WPILib'in komut tabanlı (Command-Based) altyapısı için gerekli sınıflar:
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
// Sağ ve sol taraftaki motorları sürmek için kullanılan WPILib diferansiyel sürüş sınıfı.
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
// Her alt sistemin (subsystem) miras alması gereken temel sınıf.

// DriveSubsystem sınıfı, robotun tekerleklerini ve sürüş mekanizmasını temsil eder.
public class DriveSubsystem extends SubsystemBase {

  // Sol taraftaki ön ve arka motor kontrolcü nesneleri tanımlanır. 
  private final PWMSparkMax solOnMotor = new PWMSparkMax(0);
  private final PWMSparkMax solArkaMotor = new PWMSparkMax(1);

  // Sağ taraftaki ön ve arka motor kontrolcü nesneleri tanımlanır.
  private final PWMSparkMax sagOnMotor = new PWMSparkMax(2);
  private final PWMSparkMax sagArkaMotor = new PWMSparkMax(3);

  // DifferentialDrive nesnesi; ileri/geri hız ve dönüş değerlerini alıp
  // sol ve sağ motorlara uygun güç dağılımını hesaplar.
  private final DifferentialDrive surusSistemi;

  // Kurucu metot (Constructor): DriveSubsystem nesnesi ilk oluşturulduğunda çalışır.
  public DriveSubsystem() {

    sagOnMotor.setInverted(true);
    sagArkaMotor.setInverted(true);

    // Ön motora verilen hız komutu, arka motora da aynı şekilde uygulanır.
    solArkaMotor.addFollower(solOnMotor);
    sagArkaMotor.addFollower(sagOnMotor);

    // DifferentialDrive nesnesi, sol ve sağ ana motorlarla başlatılır.
    surusSistemi = new DifferentialDrive(solOnMotor, sagOnMotor);
  }

  public void arcadeSurus(double ileriHiz, double donusHizi) {
    // Arcade drive mantığı
    surusSistemi.arcadeDrive(ileriHiz, donusHizi);
  }

  // Motorları tamamen durdurmak için yardımcı metot.
  public void durdur() {
    surusSistemi.stopMotor();
  }

  @Override
  public void periodic() {
    
  }
}