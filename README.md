# FurbyCommunicator
Essa **API** em **Java** foi feita para comunicar-se com `Furby 2012` utilizando o método de som de alta frequência do brinquedo.

### Modo de usar:
```java
public static void main(String[] args) {
   FurbyCommunicator.sendEventCommand(EventCommand.EVENT_WAKE_UP);
   FurbyCommunicator.sendFoodCommand(FoodCommand.FOOD_TASTY_GENERIC);
   FurbyCommunicator.sendActionCommand(ActionCommand.ACTION_FART);
   FurbyCommunicator.sendPersonalityCommand(PersonalityCommand.PERSONALITY_GASSBY);
}
```

Fonte dos `Communication IDs`: [iafan/Hacksby](https://github.com/iafan/Hacksby)

**OBS:** Para utilizar essa API, é OBRIGATÓRIO ter algum sistema de som conectado ao computador.
