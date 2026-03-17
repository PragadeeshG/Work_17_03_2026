package com.test1;

public class EsBuildFontMetricIndicators {
	private String fileExtension;
	private String firstBundle;
	private String buildScript;
	private String nodeBuild;
	private String browserBuild;
	private String simultaneousPlatforms;
	private String downStreamName;
	private Integer counts;
	private String trackingId;
	private String serviceVersion;
	private String entityState;

	public EsBuildFontMetricIndicators() {

	}

	public EsBuildFontMetricIndicators(String fileExtension, String firstBundle, String buildScript, String nodeBuild,
			String browserBuild, String simultaneousPlatforms, String downStreamName, Integer counts, String trackingId,
			String serviceVersion, String entityState) {
		super();
		this.fileExtension = fileExtension;
		this.firstBundle = firstBundle;
		this.buildScript = buildScript;
		this.nodeBuild = nodeBuild;
		this.browserBuild = browserBuild;
		this.simultaneousPlatforms = simultaneousPlatforms;
		this.downStreamName = downStreamName;
		this.counts = counts;
		this.trackingId = trackingId;
		this.serviceVersion = serviceVersion;
		this.entityState = entityState;
	}

	public String getFileExtension() {
		return fileExtension;
	}

	public void setFileExtension(String fileExtension) {
		this.fileExtension = fileExtension;
	}

	public String getFirstBundle() {
		return firstBundle;
	}

	public void setFirstBundle(String firstBundle) {
		this.firstBundle = firstBundle;
	}

	public String getBuildScript() {
		return buildScript;
	}

	public void setBuildScript(String buildScript) {
		this.buildScript = buildScript;
	}

	public String getNodeBuild() {
		return nodeBuild;
	}

	public void setNodeBuild(String nodeBuild) {
		this.nodeBuild = nodeBuild;
	}

	public String getBrowserBuild() {
		return browserBuild;
	}

	public void setBrowserBuild(String browserBuild) {
		this.browserBuild = browserBuild;
	}

	public String getSimultaneousPlatforms() {
		return simultaneousPlatforms;
	}

	public void setSimultaneousPlatforms(String simultaneousPlatforms) {
		this.simultaneousPlatforms = simultaneousPlatforms;
	}

	public String getDownStreamName() {
		return downStreamName;
	}

	public void setDownStreamName(String downStreamName) {
		this.downStreamName = downStreamName;
	}

	public Integer getCounts() {
		return counts;
	}

	public void setCounts(Integer counts) {
		this.counts = counts;
	}

	public String getTrackingId() {
		return trackingId;
	}

	public void setTrackingId(String trackingId) {
		this.trackingId = trackingId;
	}

	public String getServiceVersion() {
		return serviceVersion;
	}

	public void setServiceVersion(String serviceVersion) {
		this.serviceVersion = serviceVersion;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
