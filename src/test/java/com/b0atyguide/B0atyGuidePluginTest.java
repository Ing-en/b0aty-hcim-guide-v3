package com.b0atyguide;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/** Entry point for the development client and the standalone jar. */
public class B0atyGuidePluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(B0atyGuidePlugin.class);
		RuneLite.main(args);
	}
}
