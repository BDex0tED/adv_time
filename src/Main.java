import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //character choosing
        int playerHealth = 0;
        int playerLevel = 0;
        int playerDamage = 0;
        int playerSuperDamage = 0;
        int playerExperience = 0;
        int chosenCharacter = 0;
        //characters
        //ogr
        String []charactersName = {"Огр", "Колдун", "Артур агай", "Леха-медведь", "ЭраДжо"};
        int []charactersHealth = {100, 35, 55, 55, 60};
        int []charactersDamage = {40, 20, 25, 15, 35};
        int ogrSlow = 3;
        int ogrLevel = 0;
        //witch
        int witchLevel = 0;
        //Arthur agai
        int agaiLevel = 0;
        int agaiSuperDamage = 40;
        //Lexa Medved
        int bearLevel = 0;
        //EraJo
        int erajoLevel = 0;
        int erajoSuperDamage = 60;

        int damageRandom = (int) ((Math.random()*8)-2);
        int enemyRandom = (int) ((Math.random()*4));
        int enemyRandom2 = (int) ((Math.random()*4));

        String []enemyNames = {"Ваниндзя", "Бронированный Титан", "Дио", "Nigga gang"};
        int []enemyHealths = {40, 120, 140, 90};
        int []enemyDamages  = {10, 40, 40, 22};

        System.out.println("Добро пожаловать в AdventureTime");
        System.out.println("Выберите персонажа");
        System.out.println("1)Огры(Шахи)-огры очень могучий народ, живут в тайге, имеют большой запас хп.Огр сносит много хп за один удар");
        System.out.println("2)Колдуны(Али-нур)-они очень умны)) владеют магией и сносят 20урона за 1 удар. Слабость мало хп");
        System.out.println("3)Артур агай-это очень сильный персонаж, ведь он владеет c++, сшарп, джава питон ну и хз что еще. Урон 25, здоровье среднее, имеет суперудар - heck, который сносит 40хп");
        System.out.println("4)Лехи медведи-одна из самых продвинутых рас, ведь они могут печатать со скоростью 300rpm. Они настолько быстро печатают что могут наносить урон 15, здоровье вышесреднего");
        System.out.println("5)ЭраДжо-новый Джоджо который обладает быстрыми и четкими ударами хамона, также у него есть овердрайв. Слабости не имеются");
        int characterChoice = sc.nextInt();
        switch (characterChoice){
            case 1:
                playerHealth = charactersHealth[0];
                playerDamage = charactersDamage[0];
                playerLevel = ogrLevel;
                System.out.println("Вы персонажа ШахОгр");
                System.out.println(charactersName[0] + " имеет " + playerHealth+ " хп");
                System.out.println(charactersName[0] + " наносит " + playerDamage);
                System.out.println("У " + charactersName[0] +" " + playerLevel + " уровень");
                chosenCharacter = 0;
                break;
            case 2:
                playerHealth = charactersHealth[1];
                playerDamage = charactersDamage[1];
                playerLevel = witchLevel;
                System.out.println("Вы выбрали персонажа колдун");
                System.out.println(charactersName[1] + " имеет " + playerHealth+ " хп");
                System.out.println(charactersName[1] + " наносит " + playerDamage);
                System.out.println("У " + charactersName[1] + playerLevel + " уровень");
                chosenCharacter = 1;
                break;
            case 3:
                playerHealth = charactersHealth[2];
                playerDamage = charactersDamage[2];
                playerLevel = agaiLevel;
                playerSuperDamage = agaiSuperDamage;
                System.out.println("Вы выбрали персонажа Артур агай");
                System.out.println(charactersName[2] + " имеет " + playerHealth+ " хп");
                System.out.println(charactersName[2] + " наносит " + playerDamage);
                System.out.println("У " + charactersName[2] + playerLevel + " уровень");
                System.out.println("Овердрайв " + charactersName[2] +" наносит " + playerSuperDamage);
                chosenCharacter = 2;
                break;
            case 4:
                playerHealth = charactersHealth[3];
                playerDamage = charactersDamage[3];
                playerLevel = bearLevel;
                System.out.println("Вы выбрали персонажа Леха медведь");
                System.out.println(charactersName[3] + " имеет " + playerHealth+ " хп");
                System.out.println(charactersName[3] + " наносит " + playerDamage);
                System.out.println("У " + charactersName[3] + playerLevel + " уровень");
                chosenCharacter =3;
                break;
            case 5:
                playerHealth = charactersHealth[4];
                playerDamage = charactersDamage[4];
                playerLevel = erajoLevel;
                playerSuperDamage = erajoSuperDamage;
                System.out.println("Вы выбрали персонажа ЭраДжо");
                System.out.println(charactersName[4] + " имеет " + playerHealth+ " хп");
                System.out.println(charactersName[4] + " наносит " + playerDamage);
                System.out.println("У " + charactersName[4] + playerLevel + " уровень");
                System.out.println("Овердрайв " + charactersName[4] +" наносит " + playerSuperDamage);
                chosenCharacter =4;
                break;
            default:
                System.out.println("Введена неверная команда");
        }
        int enemyIndex = enemyRandom;
        int playerTrueDamage = playerDamage + damageRandom;
        int metOrNot = 0;
        boolean isGame = true;
        while(isGame){
            if(playerExperience >= 100) {
                System.out.println("Новый уровень" + playerLevel + " уровень");
                playerLevel ++;
                playerTrueDamage += 15;
                playerHealth += 20;
                playerExperience = 0;
            }
            if(playerLevel == 3) {
                System.out.println("Вы получили стэнд");
                playerTrueDamage += 50;
                playerHealth += 100;
            }
            System.out.println("Выберите следующее действие: \n1)исследовать зачарованный лес\n2)восстановится\n3)отправиться на высочайшие склоны гор;\n4)войти в темную цепь пещер");
            int makeChoice = sc.nextInt();
            switch(makeChoice) {
                case 1:
                    System.out.println("Вы вошли в зачарованный лес");
                    System.out.println("Вы прогуливались по лесу и вдруг к вам стремительно приближается " + enemyNames[enemyIndex]);
                    System.out.println(enemyNames[enemyIndex] + " наносит " + enemyDamages[enemyIndex]);
                    System.out.println("У " + enemyNames[enemyIndex] + " " +  enemyHealths[enemyIndex] + "хп");
                    String enemyName = enemyNames[enemyIndex];
                    int enemyHealth = enemyHealths[enemyIndex];
                    int enemyDamage = enemyDamages[enemyIndex];
                    boolean isBattle = true;
                    while(isBattle) {
                        System.out.println("Выберите: 1)Атака 2)Использовать ульту");
                        int battleChoice = sc.nextInt();
                        if(battleChoice == 1) {
                            enemyHealth -= playerTrueDamage;
                            System.out.println("Вы нанесли " + enemyName + playerTrueDamage + "хп");
                            System.out.println("У " + enemyName + " осталось " + enemyHealth + "хп");
                        } else if(battleChoice == 2){
                            enemyHealth -= playerSuperDamage;
                            System.out.println("Вы нанесли " + enemyName + playerSuperDamage + "хп");
                            System.out.println("У " + enemyName + " осталось " + enemyHealth + "хп");
                        }
                        if(enemyHealth==0 | enemyHealth < 0){
                            System.out.println("Вы сокрушили " + enemyName);
                            System.out.println("Вы получаете 50 к опыту");
                            playerExperience += 50;
                            break;
                        }
                        playerHealth -= enemyDamage;
                        System.out.println("Вас аттаковал "+ enemyName + " и снес " + enemyDamage + "хп");
                        if(playerHealth ==0 | playerHealth < 0) {
                            System.out.println("Вы были убиты " + enemyName + ". GAME OVER");
                            isBattle = false;
                        }
                    }
                    break;
                case 2:
                    playerHealth = charactersHealth[chosenCharacter];
                    System.out.println("Вы восстановились и теперь у вас " + playerHealth + "хп");
                    break;
                case 3:
                    System.out.println("Вы отправились в горы");
                    if(metOrNot == 1) {
                        System.out.println("Цеппели:Че пришел джёджё, давай иди, прокачивайся");
                        break;
                    } else {
                        System.out.println("В горах вы встретили монаха, он выглядил очень странно и говорил о странных вещах...");
                        System.out.println("Цеппели:Хамон.. бла-бла.. овердрайв.. хамон.. ");
                        System.out.println("Цеппели:Ты хочешь научиться моей технике?");
                        System.out.println("1)Да 2)Факюбич 3)Уйти");
                        int mountainChoice = sc.nextInt();
                        if(mountainChoice == 1) {
                            System.out.println("Вы короче прошли обучение Цеппели и теперь вы владеете хамоном. Да теперь вы точно джоджо...");
                            playerHealth += 50;
                            playerTrueDamage = playerTrueDamage + 15;
                            playerSuperDamage = playerSuperDamage + 20;
                            metOrNot = 1;
                        }else if(mountainChoice ==2){
                            System.out.println("За твои слова, ты получил звиздюлей от Цеппели и с красной попой и 1 хп ты убежал");
                            playerHealth = 1;
                            metOrNot = 1;
                        } else if(mountainChoice == 3){
                            System.out.println("Вы упустили возможность стать сильнее...");
                            metOrNot = 1;
                        }
                        break;
                    }
                case 4:
                    int otherEnemyIndex = enemyRandom;
                    int otherEnemyIndex2 = enemyRandom2;
                    String enemyName1=enemyNames[otherEnemyIndex];//1
                    int enemyHealth1=enemyHealths[otherEnemyIndex];
                    int enemyDamage1=enemyDamages[otherEnemyIndex];
                    String enemyName2=enemyNames[otherEnemyIndex2];//2
                    int enemyHealth2=enemyHealths[otherEnemyIndex2];
                    int enemyDamage2=enemyDamages[otherEnemyIndex2];

                    System.out.println("Вы вошли в пещеру и нашли лазурит, услышав странные звуки вы вошли глубже в пещеру");
                    System.out.println("Вы увидели много врагов. А именно: " + enemyName1 + "," + enemyName2);

                    System.out.println("1)В бой 2)Бежать домой");
                    int fightChoice = sc.nextInt();
                    if(fightChoice == 1){
                        System.out.println(charactersName[chosenCharacter] + " vs " + enemyName1 + " " + enemyName2);
                        System.out.println("FIGHT");
                        int enemiesHealth = enemyHealth1 + enemyHealth2;
                        int enemiesDamage = enemyDamage1 + enemyDamage2;
                        System.out.println("1)Атака 2)Суперудар");
                        int fight3Choice = sc.nextInt();
                        if(fight3Choice == 1) {
                            enemiesHealth -= playerTrueDamage;
                            System.out.println("Вы нанесли врагам " + playerTrueDamage + "хп");
                            System.out.println("У врага осталось " + enemiesHealth + "хп");
                        } else if(fight3Choice == 2) {
                            enemiesHealth -= playerSuperDamage;
                            System.out.println("Вы нанесли врагам " + playerTrueDamage + "хп");
                            System.out.println("У врага осталось " + enemiesHealth + "хп");
                        }
                        if(enemiesHealth < 0 | enemiesHealth == 0) {
                            System.out.println("Вы дали люлей всем врагам короче");
                            playerLevel +=3;
                            System.out.println("Новый уровень x3");
                            break;
                        }
                        playerHealth -= enemiesDamage;
                        System.out.println("Враг нанёс вам " + enemiesDamage + "хп");
                        System.out.println("У вас осталось " + playerHealth + "хп");
                        if(playerHealth < 0 | playerHealth == 0) {
                            System.out.println("Вы не смогли дать люлей врагам, а дали вам. GAME OVER");
                            break;
                        }
                    }
            }
        }
    }
}
