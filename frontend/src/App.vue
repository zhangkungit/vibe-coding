<script setup>
import { onMounted, reactive, ref } from 'vue'
import { createMessage, getMessages } from './services/messages'

const guestbookSection = ref(null)
const loading = ref(false)
const submitting = ref(false)
const errorMessage = ref('')

const form = reactive({
  name: '',
  content: ''
})

const messages = ref([
  {
    id: 101,
    name: 'Alice',
    content: '很喜欢这种干净直接的作品集风格，祝开发顺利。',
    createTime: '2026-03-13T10:20:00'
  },
  {
    id: 102,
    name: 'Bob',
    content: 'Vue 3 配 Spring Boot 很适合拿来做这种演示项目。',
    createTime: '2026-03-13T09:10:00'
  },
  {
    id: 103,
    name: 'Carol',
    content: '等你接入真实接口后，我还想看看 H2 控制台的效果。',
    createTime: '2026-03-12T21:45:00'
  }
])

function scrollToGuestbook() {
  guestbookSection.value?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}

async function fetchMessages() {
  loading.value = true
  errorMessage.value = ''

  try {
    const response = await getMessages()
    messages.value = response.data
  } catch (error) {
    errorMessage.value = '留言加载失败，当前显示演示数据。'
    console.error(error)
  } finally {
    loading.value = false
  }
}

async function submitMessage() {
  if (!form.name.trim() || !form.content.trim()) {
    alert('请先填写昵称和留言内容。')
    return
  }

  submitting.value = true

  try {
    await createMessage({
      name: form.name.trim(),
      content: form.content.trim()
    })

    alert('发送成功')
    form.name = ''
    form.content = ''
    await fetchMessages()
  } catch (error) {
    console.error(error)
    alert('发送失败，请检查后端服务或 CORS 配置。')
  } finally {
    submitting.value = false
  }
}

function formatTime(value) {
  if (!value) {
    return ''
  }

  const date = new Date(value)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

function getInitial(name) {
  return name?.trim()?.charAt(0)?.toUpperCase() || '?'
}

onMounted(() => {
  fetchMessages()
})
</script>

<template>
  <main class="text-white">
    <section class="mx-auto flex min-h-screen w-full max-w-6xl flex-col justify-center px-6 py-20">
      <div class="max-w-3xl">
        <p class="mb-4 text-sm uppercase tracking-[0.35em] text-sky-300">
          Simple Vibe Portfolio
        </p>
        <h1 class="text-5xl font-black tracking-tight sm:text-6xl">
          Hi, I'm Your Name
        </h1>
        <p class="mt-6 max-w-2xl text-lg leading-8 text-slate-300">
          Java Developer & Vue Enthusiast. 用一个极简却完整的前后端项目，展示从界面、接口到内存数据库写入的整条开发链路。
        </p>
        <div class="mt-10 flex flex-wrap gap-3">
          <span
            v-for="skill in ['Vue 3', 'Java', 'Spring Boot', 'H2']"
            :key="skill"
            class="rounded-full border border-white/15 bg-white/5 px-4 py-2 text-sm text-slate-200 transition duration-200 hover:scale-105 hover:bg-white/10"
          >
            {{ skill }}
          </span>
        </div>
        <button
          type="button"
          class="mt-10 rounded-full bg-accent px-6 py-3 text-sm font-semibold text-white transition hover:-translate-y-0.5 hover:bg-blue-500"
          @click="scrollToGuestbook"
        >
          给我留言
        </button>
      </div>
    </section>

    <section
      ref="guestbookSection"
      class="mx-auto w-full max-w-6xl px-6 pb-20"
    >
      <div class="grid gap-8 lg:grid-cols-[1fr,1.15fr]">
        <div class="rounded-[28px] border border-white/10 bg-white/5 p-8 backdrop-blur">
          <p class="text-sm uppercase tracking-[0.3em] text-sky-300">Guestbook</p>
          <h2 class="mt-3 text-3xl font-bold">留言板</h2>
          <p class="mt-4 text-sm leading-7 text-slate-300">
            留下你的名字和一句话。前端会调用 Spring Boot 接口，并把数据写入 H2 内存数据库。
          </p>

          <form class="mt-8 space-y-5" @submit.prevent="submitMessage">
            <div>
              <label class="mb-2 block text-sm text-slate-200" for="name">昵称</label>
              <input
                id="name"
                v-model="form.name"
                type="text"
                maxlength="30"
                placeholder="输入你的昵称"
                class="w-full rounded-2xl border border-white/10 bg-slate-900/70 px-4 py-3 text-white outline-none ring-0 transition placeholder:text-slate-500 focus:border-sky-400"
              />
            </div>

            <div>
              <label class="mb-2 block text-sm text-slate-200" for="content">留言内容</label>
              <textarea
                id="content"
                v-model="form.content"
                rows="5"
                maxlength="300"
                placeholder="写下你想说的话"
                class="w-full rounded-2xl border border-white/10 bg-slate-900/70 px-4 py-3 text-white outline-none transition placeholder:text-slate-500 focus:border-sky-400"
              />
            </div>

            <button
              type="submit"
              :disabled="submitting"
              class="w-full rounded-2xl bg-accent px-5 py-3 font-semibold text-white transition hover:bg-blue-500 disabled:cursor-not-allowed disabled:opacity-60"
            >
              {{ submitting ? '发送中...' : '发送' }}
            </button>
          </form>
        </div>

        <div class="rounded-[28px] bg-panel p-8 text-slate-900 shadow-card">
          <div class="flex items-center justify-between gap-4">
            <div>
              <p class="text-sm uppercase tracking-[0.3em] text-sky-600">Messages</p>
              <h2 class="mt-3 text-3xl font-bold text-slate-900">最新留言</h2>
            </div>
            <span class="rounded-full bg-slate-100 px-4 py-2 text-xs font-semibold text-slate-500">
              {{ loading ? '加载中' : `${messages.length} 条留言` }}
            </span>
          </div>

          <p v-if="errorMessage" class="mt-4 rounded-2xl bg-amber-50 px-4 py-3 text-sm text-amber-700">
            {{ errorMessage }}
          </p>

          <div class="mt-6 space-y-4">
            <article
              v-for="message in messages"
              :key="message.id"
              class="rounded-3xl border border-slate-200 bg-white p-5 shadow-sm transition hover:-translate-y-0.5 hover:shadow-md"
            >
              <div class="flex items-start gap-4">
                <div class="flex h-11 w-11 shrink-0 items-center justify-center rounded-full bg-sky-100 text-sm font-bold text-sky-700">
                  {{ getInitial(message.name) }}
                </div>
                <div class="min-w-0 flex-1">
                  <div class="flex flex-wrap items-center justify-between gap-2">
                    <h3 class="text-base font-semibold text-slate-900">{{ message.name }}</h3>
                    <time class="text-xs text-slate-500">{{ formatTime(message.createTime) }}</time>
                  </div>
                  <p class="mt-2 text-sm leading-7 text-slate-600">{{ message.content }}</p>
                </div>
              </div>
            </article>
          </div>
        </div>
      </div>
    </section>
  </main>
</template>
