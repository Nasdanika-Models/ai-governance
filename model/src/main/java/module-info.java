import org.nasdanika.capability.CapabilityFactory;
import org.nasdanika.models.governance.ai.capability.AiEPackageResourceSetCapabilityFactory;

module org.nasdanika.models.governance.ai {
	
	exports org.nasdanika.models.governance.ai;
	exports org.nasdanika.models.governance.ai.impl;
	exports org.nasdanika.models.governance.ai.util;
	
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.common;
	requires transitive org.nasdanika.models.threat;
		
	provides CapabilityFactory with 
		AiEPackageResourceSetCapabilityFactory;
	
}