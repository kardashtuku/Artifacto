public class Main
{
    public static void main(String[] args)
    {
        final Item.Section[] BLADES = new Item.Section[]
                {
                    new Item.Section("Blade", "Metal"),
                    new Item.Section("Hilt", "Wood"),
                    new Item.Section("Pommel", "Metal"),
                    new Item.Section("Guard", "Metal"),
                    new Item.Section("Wrap", "Textile")
                };
        final Item.Section[] AXES = new  Item.Section[]
                {
                        new Item.Section("Axe Head", "Metal"),
                        new Item.Section("Handle", "Wood"),
                        new Item.Section("Wrap", "Textile")
                };

        final Item.Section[] BOWandARROWS = new  Item.Section[]
                {
                        new Item.Section("Bow", "Wood"),
                        new Item.Section("Arrow Head", "Stone"),
                        new Item.Section("Arrow Body", "Wood")
                };
        final Item.Section[] POLEARMS = new  Item.Section[]
                {
                        new Item.Section("Pole Arm", "Metal"),
                        new Item.Section("Handle", "Wood"),
                        new Item.Section("Wrap", "Textile")
                };
        final Item.Section[] UTENSILS = new  Item.Section[]
                {
                        new Item.Section(Help.RFL(new String[]{"Fork","Spoon","Knife","Potato Peeler","Spork"}), "Metal")
                };
        final Item.Section[] DECORS = new  Item.Section[]
                {
                        new Item.Section(Help.RFL(new String[]{"Statuette","Vase","Cup","Figurine","Relic","Idol","Urn"}), "Other"),
                        new Item.Section("Embellishment", "Ornate Metal")
                };
        final Item.Section[] EXAMPLES = new  Item.Section[]
                {
                        new Item.Section("Mat", "Sec")
                };

        Item item = new Item("Steve", "None", 1, DECORS, "Decor");
        System.out.println(item.getName());
        System.out.println("("+item.getC_name()+")");
        System.out.println(item.getSectionAttributes());
    }
}