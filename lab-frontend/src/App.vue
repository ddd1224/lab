<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';

const API = 'http://localhost:8080/api/users';

const users = ref([]);
const form = ref({ id: null, name: '', email: '' });
const message = ref('');
const loading = ref(false);

async function loadUsers() {
  loading.value = true;
  try {
    const res = await axios.get(API);
    users.value = res.data;
    message.value = '';
  } catch (err) {
    message.value = '加载失败：' + (err.response?.status || err.message);
  } finally {
    loading.value = false;
  }
}

async function saveUser() {
  if (!form.value.name.trim() || !form.value.email.trim()) {
    message.value = '姓名和邮箱不能为空';
    return;
  }
  try {
    if (form.value.id) {
      await axios.put(`${API}/${form.value.id}`, {
        name: form.value.name,
        email: form.value.email
      });
      message.value = '更新成功';
    } else {
      await axios.post(API, {
        name: form.value.name,
        email: form.value.email
      });
      message.value = '新增成功';
    }
    resetForm();
    await loadUsers();
  } catch (err) {
    const status = err.response?.status;
    message.value = status === 500
      ? '保存失败：邮箱可能重复，或服务异常'
      : '保存失败：' + (status || err.message);
  }
}

function editUser(u) {
  form.value = { id: u.id, name: u.name, email: u.email };
}

function resetForm() {
  form.value = { id: null, name: '', email: '' };
}

async function deleteUser(id) {
  if (!confirm('确认删除 id=' + id + ' 吗？')) return;
  try {
    await axios.delete(`${API}/${id}`);
    message.value = '删除成功';
    await loadUsers();
  } catch (err) {
    message.value = '删除失败：' + (err.response?.status || err.message);
  }
}

onMounted(loadUsers);
</script>

<template>
  <div style="max-width: 900px; margin: 20px auto; font-family: sans-serif;">
    <h2>用户管理（Vue + Axios）</h2>

    <div style="margin-bottom: 12px;">
      <input v-model="form.name" placeholder="姓名" />
      <input v-model="form.email" placeholder="邮箱" style="margin-left: 8px;" />
      <button @click="saveUser" style="margin-left: 8px;">
        {{ form.id ? '更新' : '新增' }}
      </button>
      <button v-if="form.id" @click="resetForm" style="margin-left: 8px;">取消编辑</button>
    </div>

    <p v-if="message" style="color: #b00;">{{ message }}</p>
    <p v-if="loading">加载中...</p>

    <table border="1" cellspacing="0" cellpadding="6" width="100%">
      <thead>
        <tr>
          <th>ID</th>
          <th>姓名</th>
          <th>邮箱</th>
          <th>创建时间</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="u in users" :key="u.id">
          <td>{{ u.id }}</td>
          <td>{{ u.name }}</td>
          <td>{{ u.email }}</td>
          <td>{{ u.createdAt }}</td>
          <td>
            <button @click="editUser(u)">编辑</button>
            <button @click="deleteUser(u.id)" style="margin-left: 6px;">删除</button>
          </td>
        </tr>
        <tr v-if="users.length === 0 && !loading">
          <td colspan="5" align="center">暂无数据</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>