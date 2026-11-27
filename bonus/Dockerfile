FROM jenkins/jenkins:latest
ENV JAVA_OPTS=-Djenkins.install.runSetupWizard=false
ENV CASC_JENKINS_CONFIG=/var/jenkins_home/casc_configs/my_marvin.yml

USER root
RUN apt-get update && apt-get install -y \
    make \
    build-essential \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

USER jenkins

RUN jenkins-plugin-cli --plugins \
    configuration-as-code \
    job-dsl \
    role-strategy \
    cloudbees-folder \
    git \
    github \
    ws-cleanup \
    credentials \
    instance-identity \
    script-security \
    structs


COPY my_marvin.yml /var/jenkins_home/casc_configs/my_marvin.yml
COPY job_dsl.groovy /var/jenkins_home/casc_configs/job_dsl.groovy
