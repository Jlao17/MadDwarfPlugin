package com.maddwarf;

final class Insults
{
	private static final String[] INSULTS = {
		"Awright, yer a fud if ah hae ever seen yin!",
		"Ye ungrateful boggin swine!",
		"Fuk aff ya Hee Haw!",
		"Yer maws got baws an yer da loves it!",
		"Glaikit cunt!",
		"Glaikit wee fanny!",
		"Yer maw's yer da!",
		"Yer a fanny!",
		"Haw fannybaws, whit are you daein'?",
		"That's guid stuff yer goin awa, cunt!"
	};

	private Insults()
	{
	}

	static String[] getInsults()
	{
		return INSULTS.clone();
	}
}
