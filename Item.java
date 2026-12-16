class Item
{
    private String name;
    private String c_name;
    private String enchantment;
    private String category;
    private int age;
    private Section[] section;

    static class Section
    {
        private String materialType; // Metal, wood, etc.
        private String materialName; // Iron, oak, etc.
        private String sectionName; // Blade, hilt, etc.
        private String quality; // Dull, chipped, etc.
        private String description; // Curved, thin, etc.

        private final String[] METALS = new String[]{"Iron","Bronze","Copper","Steel"};
        private final String[] WOODS = new String[]{"Oak","Birch","Maple"};
        private final String[] TEXTILES = new String[]{"Wool","Linin","Cloth","Leather","None","None","None","None"};
        private final String[] ORNATES = new String[]{"Gold","Brass","Copper","Silver"};
        private final String[] STONE = new String[]{"Stone","Flint"};
        private final String[] OTHER = new String[]{"Glass","Metal","Porcelain","Wood","Ceramic"};

        public Section(String sectionName, String materialType)
        {
            this.materialType = materialType;
            this.sectionName = sectionName;

            if(materialType.equals("Metal")) {
                this.materialName = Help.RFL(METALS);
                this.quality = Help.RFL(new String[]{"Corroded","Rusting","Fair","Good","Polished"});
            } else if (materialType.equals("Wood")) {
                this.materialName = Help.RFL(WOODS);
                this.quality = Help.RFL(new String[]{"Rotted","Chipped","Fair","Good","Polished"});
            } else if (materialType.equals("Textile")) {
                this.materialName = Help.RFL(TEXTILES);
                this.quality = Help.RFL(new String[]{"Ripped","Tearing","Fair","Good","Perfect"});
            } else if (materialType.equals("Ornate Metal")) {
                this.materialName = Help.RFL(ORNATES);
                this.quality = Help.RFL(new String[]{"Corroded","Rusting","Fair","Good","Polished"});
            } else if (materialType.equals("Stone")) {
                this.materialName = Help.RFL(STONE);
                this.quality = Help.RFL(new String[]{"Cracked","Chipped","Fair","Polished"});
            } else if (materialType.equals("Other")) {
                this.materialName = Help.RFL(OTHER);
                this.quality = Help.RFL(new String[]{"Shattered","Chipped","Fair","Good","Polished"});
            }

            if (sectionName.equals("Blade")) {
                this.description = Help.RFL(new String[]{"Curved","Thrusting","Short","Arming","Long","Great"});
            } else if (sectionName.equals("Axe Head")) {
                this.description = Help.RFL(new String[]{"Wood","War","Hatchet"});
            } else if (sectionName.equals("Pole Arm")) {
                this.description = Help.RFL(new String[]{"Spear","Glaive","Halbard","Poleaxe"});
            } else if (sectionName.equals("Bow")) {
                this.description = Help.RFL(new String[]{"Long","Short","Compound"});
            } else if (sectionName.equals("Arrow Head")) {
                this.description = Help.RFL(new String[]{"Blunt","Wide","Narrow"});
            } else if (sectionName.equals("Arrow Body")) {
                this.description = Help.RFL(new String[]{"Bolt-like","Long","Basic"});
            } else
            {
                this.description = "";
            }
        }

        public String getMaterialType() {
            return materialType;
        }
        public String getMaterialName() {
            return materialName;
        }
        public String getQuality() {
            return quality;
        }
        public String getSectionName() {
            return sectionName;
        }
        public String getDescription() {
            return description;
        }
    }

    public Item(String name, String enchantment, int age, Section[] section, String category)
    {
        this.name = name;
        this.category = category;
        this.enchantment = enchantment;
        this.age = age;
        this.section = section;
        if((this.section[0].getDescription()+" "+this.category).equalsIgnoreCase("Curved Sword"))
        {
            this.c_name = this.section[0].getMaterialName()+" "+Help.RFL(new String[]{"Messer","Cutlass","Saber","Falchion","Shamshir"});
        }
        else {
            this.c_name = this.section[0].getMaterialName() + " " + this.section[0].getDescription() + " " + this.category;
        }
    }
    public String getName() {
        return name;
    }
    public String getEnchantment() {
        return enchantment;
    }
    public int getAge() {
        return age;
    }
    public Section[] getSections() {
        return section;
    }
    public String getCategory() {return category;}
    public String getSectionAttributes()
    {
        String finalString = "";
        for (int i = 0; i < this.section.length; i++)
        {
            finalString = finalString + "\n"+this.section[i].getSectionName();
            finalString = finalString + "\nMaterial: "+this.section[i].getMaterialName()+"\nDescription: "+this.section[i].getDescription()+"\nQuality: "+this.section[i].getQuality()+"\n";
        }
        return finalString;
    }
    public String getC_name() {
        return this.c_name;
    }
}
