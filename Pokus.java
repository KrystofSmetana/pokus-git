import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Pokus here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pokus extends Actor
{
    private int cisloObrazku = 1;
    private int odpocet = 0;
    
    public void act()
    {
        odpocet++;
        if (odpocet > 30)
        {
            odpocet = 0;
            cisloObrazku++;
            if (cisloObrazku > 2)
            {
                cisloObrazku = 1;
            }
            setImage("apple"+cisloObrazku+".png");
        }
    }
}
