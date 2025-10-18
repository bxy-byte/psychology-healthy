package com.jeesite.modules.emotion.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Date;
import com.jeesite.common.mybatis.annotation.JoinTable;
import com.jeesite.common.mybatis.annotation.JoinTable.Type;
import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * emotion_videoEntity
 * @author ztf
 * @version 2024-03-04
 */
@Table(name="emotion_video", alias="a", label="emotion_video信息", columns={
		@Column(name="video_id", attrName="videoId", label="视频编号，与emotion_result中的video_id对应", isPK=true),
		@Column(name="pidcard", attrName="pidcard", label="身份证号，与subject_information中的pidcard对应"),
		@Column(name="video_name", attrName="videoName", label="视频名称", queryType=QueryType.LIKE),
		@Column(name="video_path", attrName="videoPath", label="视频存储地址"),
		@Column(name="nir_video_path", attrName="nirVideoPath", label="红外视频存储地址"),
		@Column(name="video_size", attrName="videoSize", label="视频大小", isUpdateForce=true),
		@Column(name="status", attrName="status", label="视频状态", comment="视频状态:0/未分析; 1/分析完成; 2/分析中;3/无效视频", isUpdate=false),
		@Column(name="created_at", attrName="createdAt", label="创建时间"),
		@Column(name="updated_at", attrName="updatedAt", label="更新时间", isUpdateForce=true),
		@Column(name="test_number", attrName="testNumber", label="测试编码"),
		@Column(name="test_number_name", attrName="testNumberName", label="测试编任务名称"),
	}, orderBy="a.video_id DESC"
)
public class EmotionVideo extends DataEntity<EmotionVideo> {
	
	private static final long serialVersionUID = 1L;
	private String videoId;		// 视频编号，与emotion_result中的video_id对应
	private String pidcard;		// 身份证号，与subject_information中的pidcard对应
	private String videoName;		// 视频名称
	private String videoPath;		// 视频存储地址
	private String nirVideoPath;		// 红外视频存储地址
	private Integer videoSize;		// 视频大小
	private Date createdAt;		// 创建时间
	private Date updatedAt;		// 更新时间
	private String testNumber;
	private String testNumberName;  // 测试任务名称

	public String getTestNumberName() {
		return testNumberName;
	}

	public void setTestNumberName(String testNumberName) {
		this.testNumberName = testNumberName;
	}

	public String getTestNumber() {
		return testNumber;
	}

	public void setTestNumber(String testNumber) {
		this.testNumber = testNumber;
	}

	public EmotionVideo() {
		this(null);
	}
	
	public EmotionVideo(String id){
		super(id);
	}
	
	public String getVideoId() {
		return videoId;
	}

	public void setVideoId(String videoId) {
		this.videoId = videoId;
	}
	
	@NotBlank(message="身份证号，与subject_information中的pidcard对应不能为空")
	@Size(min=0, max=18, message="身份证号，与subject_information中的pidcard对应长度不能超过 18 个字符")
	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
	}
	
	@NotBlank(message="视频名称不能为空")
	@Size(min=0, max=255, message="视频名称长度不能超过 255 个字符")
	public String getVideoName() {
		return videoName;
	}

	public void setVideoName(String videoName) {
		this.videoName = videoName;
	}
	
	@NotBlank(message="视频存储地址不能为空")
	@Size(min=0, max=255, message="视频存储地址长度不能超过 255 个字符")
	public String getVideoPath() {
		return videoPath;
	}

	public void setVideoPath(String videoPath) {
		this.videoPath = videoPath;
	}
	
	@NotBlank(message="红外视频存储地址不能为空")
	@Size(min=0, max=255, message="红外视频存储地址长度不能超过 255 个字符")
	public String getNirVideoPath() {
		return nirVideoPath;
	}

	public void setNirVideoPath(String nirVideoPath) {
		this.nirVideoPath = nirVideoPath;
	}
	
	public Integer getVideoSize() {
		return videoSize;
	}

	public void setVideoSize(Integer videoSize) {
		this.videoSize = videoSize;
	}
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="创建时间不能为空")
	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}
	
}