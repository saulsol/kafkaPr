### 구성 
<img width="600" height="350" alt="image" src="https://github.com/user-attachments/assets/fd1cb09f-3d2a-4add-9412-90d318332ee7" />

### Ansible setting.yml
```
---
- name: install Confluent Kafka KRaft
  hosts: kafka_kraft
  become: yes

  tasks:

    - name: Add Kafka group
      ansible.builtin.group:
        name: kafka
        gid: 1001
        system: false

    - name: Add Kafka user
      ansible.builtin.user:
        name: kafka
        shell: /bin/bash
        uid: 1001
        group: kafka
        comment: User for Kafka Cluster

    - name: Create /engine directory
      ansible.builtin.file:
        path: /engine
        state: directory
        owner: kafka
        group: kafka
        mode: '0755'

    - name: Extract Confluent Kafka
      ansible.builtin.unarchive:
        src: /home/ec2-user/downloads/confluent-7.6.1.tar.gz
        dest: /engine
        copy: true
        owner: kafka
        group: kafka

    - name: Create /data directory
      ansible.builtin.file:
        path: /data
        state: directory
        owner: kafka
        group: kafka
        mode: '0755'

    - name: Create /src directory
      ansible.builtin.file:
        path: /src
        state: directory
        owner: kafka
        group: kafka
        mode: '0755'

    - name: Create /log directory
      ansible.builtin.file:
        path: /log
        state: directory
        owner: kafka
        group: kafka
        mode: '0755'

    - name: Create Kafka log directory
      ansible.builtin.file:
        path: /data/kafka-logs
        state: directory
        owner: kafka
        group: kafka
        mode: '0755'
```
