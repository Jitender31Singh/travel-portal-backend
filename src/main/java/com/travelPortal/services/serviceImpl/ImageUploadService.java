package com.travelPortal.services.serviceImpl;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class ImageUploadService {

    @Value("${hostinger.sftp.host}")
    private String host;

    @Value("${hostinger.sftp.username}")
    private String username;

    @Value("${hostinger.sftp.password}")
    private String password;

    @Value("${hostinger.sftp.image-path}")
    private String remotePath;

    public String upload(
            MultipartFile file)
            throws Exception {

        String fileName =
                UUID.randomUUID()
                        + "_"
                        + file.getOriginalFilename();

        JSch jsch = new JSch();

        Session session =
                jsch.getSession(
                        username,
                        host,
                        22
                );

        session.setPassword(password);

        session.setConfig(
                "StrictHostKeyChecking",
                "no"
        );

        session.connect();

        ChannelSftp channel =
                (ChannelSftp)
                        session.openChannel(
                                "sftp"
                        );

        channel.connect();

        channel.put(
                file.getInputStream(),
                remotePath + fileName
        );

        channel.disconnect();

        session.disconnect();

        return "https://yourdomain.com/images/packages/"
                + fileName;
    }
}