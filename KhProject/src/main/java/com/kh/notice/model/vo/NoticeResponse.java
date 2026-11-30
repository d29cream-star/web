package com.kh.notice.model.vo;

import com.kh.notice.model.dto.AttachmentDto;
import com.kh.notice.model.dto.NoticeDto;

public record NoticeResponse(NoticeDto notice, AttachmentDto at) {

}
