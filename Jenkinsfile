pipeline {
  agent any
  options { timestamps() }
  environment {
    BASE_URL = credentials('FAKE_REST_API_BASE_URL')
  }
  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Build Docker Image') {
      steps {
        sh 'docker build -t bookstore-tests:latest .'
      }
    }
    stage('Run Tests in Container') {
      steps {
        sh 'mkdir -p target && docker run --rm -e BASE_URL=${BASE_URL} -v ${WORKSPACE}/target:/app/target bookstore-tests:latest'
      }
    }
  }
  post {
    always {
      junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
      archiveArtifacts artifacts: 'target/reports/**', fingerprint: true, allowEmptyArchive: true
    }
  }
}


