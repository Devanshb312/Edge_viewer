#include <jni.h>
#include <opencv2/opencv.hpp>

extern "C" JNIEXPORT jbyteArray JNICALL
Java_com_edgeviewer_MainActivity_processFrame(
        JNIEnv *env,
        jobject,
        jbyteArray frameData,
        jint width,
        jint height) {

    jbyte *data = env->GetByteArrayElements(frameData, nullptr);
    // Expecting NV21 / YUV data - convert accordingly
    cv::Mat yuv(height + height/2, width, CV_8UC1, (unsigned char *) data);
    cv::Mat bgr;
    cv::cvtColor(yuv, bgr, cv::COLOR_YUV2BGR_NV21);

    cv::Mat gray;
    cv::cvtColor(bgr, gray, cv::COLOR_BGR2GRAY);
    cv::Mat edges;
    cv::Canny(gray, edges, 100, 200);

    int outSize = edges.total();
    jbyteArray output = env->NewByteArray(outSize);
    env->SetByteArrayRegion(output, 0, outSize, (jbyte*)edges.data);

    env->ReleaseByteArrayElements(frameData, data, 0);
    return output;
}
