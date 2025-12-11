
void main() {
/*List<Playable> players =  new ArrayList<>();
players.add(new MusicPlayer());
players.add(new VideoPlayer());

for(Playable player :players){

    player.play();
}*/
   Validator[] validators ={
           new EmailValidator(),
           new PasswordValidator()
   };
    System.out.println(
            validators[0].isValid("vasya@mail.ru")+"\n"
              +validators[1].isValid("745345")+"\n"
    );

}
